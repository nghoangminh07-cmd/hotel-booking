
package com.hotelbooking.service;

import com.hotelbooking.entity.Customer;
import com.hotelbooking.entity.User;
import com.hotelbooking.entity.UserRole;

import com.hotelbooking.repository.CustomerRepository;
import com.hotelbooking.repository.UserRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerRegistrationServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private CustomerRegistrationService registrationService;


    @Test
    void shouldRegisterCustomerSuccessfully() {

        String email = "alice@example.com";
        String rawPassword = "StrongPass123";

        Customer savedCustomer = new Customer(
                "Alice Smith",
                email,
                "0123456789",
                "Hanoi"
        );

        User savedUser = mock(User.class);

        when(userRepository.existsByEmail(email))
                .thenReturn(false);

        when(customerRepository.existsByEmail(email))
                .thenReturn(false);

        when(customerRepository.save(any(Customer.class)))
                .thenReturn(savedCustomer);

        when(passwordEncoder.encode(rawPassword))
                .thenReturn("encoded-password");

        when(userRepository.save(any(User.class)))
                .thenReturn(savedUser);

        when(savedUser.getId()).thenReturn(100L);

        Long result = registrationService.registerCustomer(
                " Alice Smith ",
                " ALICE@EXAMPLE.COM ",
                rawPassword,
                "0123456789",
                "Hanoi"
        );

        assertEquals(100L, result);

        ArgumentCaptor<Customer> customerCaptor =
                ArgumentCaptor.forClass(Customer.class);

        verify(customerRepository).save(customerCaptor.capture());

        assertEquals(
                "Alice Smith",
                customerCaptor.getValue().getFullName()
        );

        assertEquals(
                email,
                customerCaptor.getValue().getEmail()
        );

        ArgumentCaptor<User> userCaptor =
                ArgumentCaptor.forClass(User.class);

        verify(userRepository).save(userCaptor.capture());

        User actualUser = userCaptor.getValue();

        assertEquals(email, actualUser.getEmail());

        assertEquals(
                "encoded-password",
                actualUser.getPasswordHash()
        );

        assertEquals(
                UserRole.CUSTOMER,
                actualUser.getRole()
        );

        assertSame(
                savedCustomer,
                actualUser.getCustomer()
        );

        verify(passwordEncoder).encode(rawPassword);
    }


    @Test
    void shouldRejectDuplicateUserEmail() {

        String email = "alice@example.com";

        when(userRepository.existsByEmail(email))
                .thenReturn(true);

        assertThrows(
                IllegalArgumentException.class,
                () -> registrationService.registerCustomer(
                        "Alice Smith",
                        email,
                        "StrongPass123",
                        "0123456789",
                        "Hanoi"
                )
        );

        verify(userRepository).existsByEmail(email);

        verify(customerRepository, never())
                .save(any(Customer.class));

        verify(userRepository, never())
                .save(any(User.class));

        verify(passwordEncoder, never())
                .encode(anyString());
    }


    @Test
    void shouldRejectExistingCustomerWithoutVerification() {

        String email = "alice@example.com";

        when(userRepository.existsByEmail(email))
                .thenReturn(false);

        when(customerRepository.existsByEmail(email))
                .thenReturn(true);

        assertThrows(
                IllegalArgumentException.class,
                () -> registrationService.registerCustomer(
                        "Alice Smith",
                        email,
                        "StrongPass123",
                        "0123456789",
                        "Hanoi"
                )
        );

        verify(customerRepository).existsByEmail(email);

        verify(customerRepository, never())
                .save(any(Customer.class));

        verify(userRepository, never())
                .save(any(User.class));

        verify(passwordEncoder, never())
                .encode(anyString());
    }


    @Test
    void shouldRejectPasswordShorterThanEightCharacters() {

        assertThrows(
                IllegalArgumentException.class,
                () -> registrationService.registerCustomer(
                        "Alice Smith",
                        "alice@example.com",
                        "short12",
                        "0123456789",
                        "Hanoi"
                )
        );

        verifyNoInteractions(
                customerRepository,
                userRepository,
                passwordEncoder
        );
    }


    @Test
    void shouldRejectPasswordExceedingBcryptByteLimit() {

        String longPassword = "é".repeat(37);

        assertThrows(
                IllegalArgumentException.class,
                () -> registrationService.registerCustomer(
                        "Alice Smith",
                        "alice@example.com",
                        longPassword,
                        "0123456789",
                        "Hanoi"
                )
        );

        verifyNoInteractions(
                customerRepository,
                userRepository,
                passwordEncoder
        );
    }
}

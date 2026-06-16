package com.fintech.transactions;

import com.fintech.transactions.application.TransactionService;
import com.fintech.transactions.domain.Transaction;
import com.fintech.transactions.infrastructure.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest
public class TransactionServiceTest {
    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private TransactionService transactionService;

    public TransactionServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testSaveTransaction() {
        Transaction transaction = new Transaction("1", "1234567890", 100.0, "USD", "2024-06-12T10:00:00Z");
        when(transactionRepository.save(transaction)).thenReturn(transaction);
        Transaction savedTransaction = transactionService.saveTransaction(transaction);
        assertEquals(transaction, savedTransaction);
    }

    @Test
    public void testGetAllTransactions() {
        Transaction transaction1 = new Transaction("1", "1234567890", 100.0, "USD", "2024-06-12T10:00:00Z");
        Transaction transaction2 = new Transaction("2", "0987654321", 200.0, "EUR", "2024-06-12T11:00:00Z");
        List<Transaction> transactions = Arrays.asList(transaction1, transaction2);
        when(transactionRepository.findAll()).thenReturn(transactions);
        List<Transaction> result = transactionService.getAllTransactions();
        assertEquals(transactions, result);
    }
}
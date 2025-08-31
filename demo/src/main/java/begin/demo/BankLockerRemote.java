package begin.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BankLockerRemote extends JpaRepository<BankLocker, Integer> {


    List<BankLocker> findByStatus(String status);

    List<BankLocker> findByCustomerNameContaining(String customerName);

    List<BankLocker> findByStatusAndCustomerNameContaining(String status, String customerName);
}

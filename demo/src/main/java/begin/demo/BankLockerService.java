package begin.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BankLockerService {
    @Autowired
    private BankLockerRemote remote;

    public BankLocker implementSave(BankLocker bankLocker) {
        return remote.save(bankLocker);
    }

    public List<BankLocker> getAllLockers() {
        return remote.findAll();
    }

    public void deleteLocker(Integer id) {
        remote.deleteById(id);
    }

    public BankLocker getLockerById(Integer id) {
        return remote.findById(id).orElse(null);
    }

    public List<BankLocker> getFilteredLockers(String status, String customerName) {
        System.out.println(status.isBlank() + " " + customerName.isBlank());
        if (status != null && !status.isBlank() && customerName != null && !customerName.isBlank()) {
            return remote.findByStatusAndCustomerNameContaining(status, customerName);
        } else if (status != null && !status.isBlank()) {
            return remote.findByStatus(status);
        } else if (customerName != null && !customerName.isBlank()) {

            return remote.findByCustomerNameContaining(customerName);
        } else {
            return remote.findAll();
        }
    }
}

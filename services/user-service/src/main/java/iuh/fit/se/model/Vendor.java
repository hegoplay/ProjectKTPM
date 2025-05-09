package iuh.fit.se.model;

import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;
import java.util.List;

@Data
public class Vendor {

    @Id
    private String vendorId;

    private LocalDate joinedDate;
    private String shopName;
    private String shopDescription;
//    private List<Voucher> vouchers;
    private User user;

}
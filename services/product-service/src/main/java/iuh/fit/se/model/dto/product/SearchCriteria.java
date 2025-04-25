package iuh.fit.se.model.dto.product;

import lombok.Data;

//@Data
//public class SearchCriteria {
//    String name;
////    String location;
//    Double minPrice;
//    Double maxPrice;
//    boolean isNew;
//    Double minRating;
//    String sort;
//}

public record SearchCriteria( 
  String productName,
//  String location;
  Double minPrice,
  Double maxPrice,
  Boolean isNew,
  Double minRating,
  String sort
  )
{}
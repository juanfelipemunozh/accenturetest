package com.apibackend.accenturetest.domain.model;

import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Branch {
    private Long id;
    private String name;
    private Long franchiseId;
    private List<Product> products = new ArrayList<>();
}

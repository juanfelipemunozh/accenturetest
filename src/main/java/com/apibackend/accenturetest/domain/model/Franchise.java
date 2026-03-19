package com.apibackend.accenturetest.domain.model;

import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Franchise {
    private Long id;
    private String name;
    private List<Branch> branches = new ArrayList<>();
}

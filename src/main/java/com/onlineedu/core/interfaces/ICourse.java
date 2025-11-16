package com.onlineedu.core.interfaces;

import java.math.BigDecimal;

public interface ICourse {
    String getId();
    String getTitle();
    String getDescription();
    BigDecimal getPrice();
}
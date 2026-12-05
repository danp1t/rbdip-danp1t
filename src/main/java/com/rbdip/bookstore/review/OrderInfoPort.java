package com.rbdip.bookstore.review;

public interface OrderInfoPort {
    boolean isEmpty();
    boolean isEmptyItems();

    record OrderInfo(){}
    record OrderItemsInfo(){}
}

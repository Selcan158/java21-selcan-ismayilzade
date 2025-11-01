package az.developia.ecommers_Selcan.security;

import java.util.Arrays;
import java.util.List;

public class AuthorityList {

    public static final List<String> ADMIN_AUTHORITIES = Arrays.asList(
        "ROLE_ADD_PRODUCT",
        "ROLE_ADMIN",
        "ROLE_UPDATE_PRODUCT",
        "ROLE_DELETE_PRODUCT",
        "ROLE_GET_PRODUCT_LIST",
        "ROLE_GET_PRODUCT",
        "ROLE_SEARCH_PRODUCT",
        "ROLE_VIEW_ORDERS"
    );

    public static final List<String> CUSTOMER_AUTHORITIES = Arrays.asList(
        "ROLE_GET_PRODUCT",
        "ROLE_CUSTOMER",
        "ROLE_SEARCH_PRODUCT",
        "ROLE_ADD_TO_BASKET",
        "ROLE_MAKE_ORDER",
        "ROLE_VIEW_OWN_ORDERS"
    );
}

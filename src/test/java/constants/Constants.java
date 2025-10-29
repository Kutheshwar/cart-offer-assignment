package constants;

public interface Constants {
    public static final String PROTOCOL = "http";
    public static final String SERVER_IP = "localhost";
    public static final String PORT = "1080";
    public static final String APPLY_CART_OFFER = "/api/v1/cart/apply_offer";
    public static final String USER_SEGMENT = "/api/v1/user_segment";
    public static final String REST_API_IP = PROTOCOL+"://"+SERVER_IP+":"+PORT;
    public static final String FLATX_SEGMENT = "p1";
    public static final String FLATPER_SEGMENT = "p2";
    public static final String NOOFFER_SEGMENT = "p3";
    public static final String OFFER_VALUE = "10";

}

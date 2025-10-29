package library;

import static constants.Constants.*;

public class CartOffer {

    public static int calculateCartOfferBasedOnSegment(String segment, String amount)
    {
        int actualAmount = Integer.parseInt(amount);
        int offerAmount = Integer.parseInt(OFFER_VALUE);
        if(segment.equals(FLATX_SEGMENT)) //For Segment P1, where FLATX offer is applied
        {
            return (actualAmount-offerAmount);
        }
        else if(segment.equals(FLATPER_SEGMENT)) //For Segment P2, where FLAT % x offer is applied
        {
            return actualAmount - (actualAmount*offerAmount/100);
        }
        else
        { //For Segment P3, where no offer is applied
            return actualAmount;
        }
    }

}

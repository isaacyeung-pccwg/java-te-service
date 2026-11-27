update tblOvTrvl set HotelStar1 = '3.0' where FormStatus IN ('W', 'H') and HotelStar1 is null and Dest1 != '' limit 136;
update tblOvTrvl set HotelStar2 = '3.0' where FormStatus IN ('W', 'H') and HotelStar2 is null and Dest2 != '' limit 10;
update tblOvTrvl set HotelStar3 = '3.0' where FormStatus IN ('W', 'H') and HotelStar3 is null and Dest3 != '' limit 5;
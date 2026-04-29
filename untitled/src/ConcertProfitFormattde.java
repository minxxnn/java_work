public class ConcertProfitFormattde {
    public static void  main(String[]args) {

        int ticketPrice     =   99000;
        int totalSeat       =   15000;
        int soldSeat        =   14750;
        int unsoldSeat      =   totalSeat   -   soldSeat;
        long totalRevenue   =   (long)  ticketPrice *   soldSeat;
        int soldRate        =   soldSeat    *   100 / totalSeat;

        String report    = """
                =======================
                   IVE 콘서트 수익 현황
                =======================
                티켓 가격   :   %,d원
                판매 좌석   :   %,d석
                미판매 좌석  :   %,d석
                총 수익    :   %,d원
                판매율     :   %d%%
                =======================
                """.formatted(ticketPrice, soldSeat, unsoldSeat, totalRevenue, soldRate);
        System.out.println(report);
    }
}

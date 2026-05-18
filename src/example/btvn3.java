package example;

public class btvn3 {
    public static class CurrencyConverter {
        private static double rate;
        public static void setRate(double r){
            if (r <= 0) {
                System.out.println("lỗi");
                return;
            }
            rate = r;

        }
        public static double getRate(){
            return  rate;
        }
        public  static  double toUSD(int vnd){
            if (vnd < 0) {
                System.out.println("lỗi");
                return 0;
            }

            return vnd/rate;
        }
        public static String formatUSD(double usd) {
            return String.format("%.2f USD", usd);
        }
        public static void main(String[] args) {
            setRate(25000);
            int vnd = 5200000;
            double usd = toUSD(vnd);
            System.out.println("Tỉ giá hiện tại: " + getRate());
            System.out.println("Số tiền VND: " + vnd);
            System.out.println("Quy đổi sang USD: " + formatUSD(usd));
        }

    }


}

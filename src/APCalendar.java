public class APCalendar {
    public static boolean isLeapYear(int year) {
        if (year % 4 == 0 & year % 100 != 0 & year % 400 != 0) return true;
        if (year % 4 == 0 & year % 100 == 0 & year % 400 == 0) return true;
        return false;
    }
//        if(year%4 == 0){
//            if( year%100 == 0 ){
//                if(year%400 == 0){
//                    return true;
//                }
//                return false;
//            }
//            return true;
//        }
//        return false;
//    }

//


//    public static int numberOfLeapYears(int year1, int year2){
//   int years;
//        for(int i = year1; i <= year2; i++ ){
//      if(isLeapYear(i)==true){
//          years++;
//      }
//      return years;
//    }
//
//    private static int firstDayOfYear(int year){
//
//
//    }
//
//    private static int dayOfYear(int month, int day, int year){
//
//
//    }
//
//    public static int dayOfWeek(int month, int day, int year){
//
//
//    }
    }

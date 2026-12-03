// class JudgeAnalytics {
//     private int submit = 0;
//     private int run = 0;

//     public void countRun() {
//         run++;
//     }

//     public void countSubmit() {
//         submit++;
//     }

//     public int getRunCount() {
//         return run;
//     }

//     public int getSubmitCount() {
//         return submit;
//     }

// }


// public class Main {
//     public static void main(String[] args) {
//         JudgeAnalytics judgeAnalytics = new JudgeAnalytics();
//         judgeAnalytics.countRun();
//         judgeAnalytics.countSubmit();

//         // Create another instance of JudgeAnalytics which is different from the first one
//         JudgeAnalytics judgeAnalytics2 = new JudgeAnalytics();
//         judgeAnalytics2.countRun();

//         System.out.println("Run Count: " + judgeAnalytics.getRunCount());
//     }
// }

/**
 * Above both the object are created it's own instance that's the issue
 */

// Using singleton pattern





// Eager loading
// safe thread
// class JudgeAnalytics {
//     private static final JudgeAnalytics judgeAnalytics = new JudgeAnalytics();

//     private JudgeAnalytics(){};

//     public static JudgeAnalytics getInstance() {
//         return judgeAnalytics;
//     }
// }

// lazy loading

// class JudgeAnalytics {
//     private static JudgeAnalytics judgeAnalytics;
    
//     private JudgeAnalytics() {};

//     public static JudgeAnalytics getInstance() {
//         if (judgeAnalytics == null) {
//             judgeAnalytics = new JudgeAnalytics();
//         }

//         return judgeAnalytics;
//     }
// }

// class JudgeAnalytics {
//     private static JudgeAnalytics judgeAnalytics;
    
//     private JudgeAnalytics() {};

//     // Using synchronized way that is not efficient
//     public static synchronized  JudgeAnalytics getInstance() {
//         if (judgeAnalytics == null) {
//             judgeAnalytics = new JudgeAnalytics();
//         }

//         return judgeAnalytics;
//     }
// }

// class JudgeAnalytics {
//     private static volatile  JudgeAnalytics judgeAnalytics;
    
//     private JudgeAnalytics() {};

//     public static JudgeAnalytics getInstance() {
//         if (judgeAnalytics == null) {
//             synchronized (JudgeAnalytics.class) {
//                 if(judgeAnalytics == null) {
//                     judgeAnalytics = new JudgeAnalytics();
//                 }
//             }
//         }

//         return judgeAnalytics;
//     }
// }


class JudgeAnalytics {
    private JudgeAnalytics() {};

    private static class Holder {
        private static final JudgeAnalytics judgeAnalytics = new JudgeAnalytics();
    }

    public static JudgeAnalytics getInstance() {
        return Holder.judgeAnalytics;
    }
}


class Main {
    public static void main(String[] args) {
        JudgeAnalytics judgeAnalytics = JudgeAnalytics.getInstance();
        JudgeAnalytics judgeAnalytics2 = JudgeAnalytics.getInstance();

        // Here both the object are same instance
        System.out.println(judgeAnalytics);
        System.out.println(judgeAnalytics2); 
    }
}
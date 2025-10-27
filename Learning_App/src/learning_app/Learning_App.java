/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package learning_app;

/**
 *
 * @author Sanket Bharat Bhoir
 */
public class Learning_App {

    public static void main(String[] args) {
        Main_Login1 ml = new Main_Login1();
        ProgressBar pf = new ProgressBar();
              pf.setVisible(true);
 
        for(int i=1; i<=100; ++i) {
            try {
                Thread.sleep(40);
                pf.percent.setText(i + "%");
                pf.progressbar.setValue(i);
                
                if(i==10)
                {
                    pf.loading.setText("Loading...");
                    
                }
                if(i==40)
                {
                    pf.loading.setText("Please Wait...");
                }
                if(i==70)
                {
                    pf.loading.setText("Few Seconds to Go...");
                }
                if(i==95)
                {
                    pf.loading.setText("Done Succesfully...");
                }
                if(i==100)
                {
                    pf.setVisible(false);
                    ml.show();
                } else {
                }
            } catch(InterruptedException ex)
            {
            }
    }
    }
}

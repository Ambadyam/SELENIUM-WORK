package testpacket;

import java.io.IOException;

import org.testng.annotations.Test;

import basepacket.Houseofbase;
import pagepacket.Houseof;

public class Bwdtestpage extends Houseofbase {

    @Test
    public void testPageMethods() throws IOException  {
    	
        Houseof page = new Houseof(driver);
        
        page.titleverification();
        
        //page.verifyLogin();
        
        page.logclick();
        
        page.formsub();
        
        page.hoverover();
        
      //  page.dropdown();
       
        page.hoverover2();
        
       page.producttocart();
       
       page.end();
       
       
        
    }
}

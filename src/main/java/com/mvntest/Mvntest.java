package com.mvntest;

import org.htmlunit.*;
import org.htmlunit.html.*;

public class Mvntest
{

    public static void main(String[] args) throws Exception
    {
        WebClient webClient=new WebClient();
        HtmlPage p=webClient.getPage("https://www.toutiao.com/c/user/token/MS4wLjABAAAA6Ftyf-tftfbjp1u_TEz6kpY77ZlPaYRV0UsfXkF2UsM/");
        System.out.println(p.asXml());
    }
}

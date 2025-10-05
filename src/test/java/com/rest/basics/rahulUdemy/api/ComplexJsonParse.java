package com.rest.basics.rahulUdemy.api;

import com.rest.basics.rahulUdemy.ReusableFiles.payload;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {
    public static void main(String[] args){
        JsonPath js = new JsonPath(payload.CoursePrice());

        int count = js.getInt("courses.size()");
        System.out.println("count ---" +count);

        //Print the Purchase Amount
        int totalAmount =js.getInt("dashboard.purchaseAmount");
        System.out.println("totalAmount ---" +totalAmount);

        //Print Title of the First Course
        String titleFirstCourse =js.getString("courses[0].title");
        System.out.println("titleFirstCourse ---" +titleFirstCourse);

        //Print All course titles and their respective Prices
        for(int i=0;i<count;i++) {
            String courseTitles = js.get("courses[" + i + "].title");
            System.out.println("courseTitles ---" +courseTitles);
            System.out.println("Price ---" +js.get("courses[" + i + "].price").toString());
            System.out.println("Copies ---" +js.get("courses[" + i + "].copies").toString());
        }

        //Print No of copies sold by RPA Course
            for(int j=0;j<count;j++){
                String courseTitle = js.get("courses["+j+"].title");
                if(courseTitle.equalsIgnoreCase("RPA")){
                int copies = js.get("courses["+j+"].copies");
                    System.out.println("RPA Number of copies ---" +copies);
                break;
            }
        }



    }
}

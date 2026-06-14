package com.company.controller;


import com.company.model.Person;
import java.io.*;
import java.util.ArrayList;

public class FileC {


    public void WriteInF(Person phoneBook) {    // write in file
        File file = new File("phoneBook.txt");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file,true))){
            writer.write("\n"+phoneBook.getFirstName());
            writer.write("\n"+phoneBook.getLastName());
            writer.write("\n"+phoneBook.getADDRESS());
            writer.write("\n"+phoneBook.getPHONENUMBER());

        } catch (IOException e) {
            System.out.println("IOException in setPhoneNumber: "+e.getMessage());
        }

    }

    public int fileSize(){   // find a size of file
        File file = new File("phoneBook.txt");
        int size=0;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))){

            reader.readLine();

            while (reader.readLine() != null){
                reader.readLine();
                reader.readLine();
                reader.readLine();
                reader.readLine();
                size++;
            }
            return size;
        }catch (IOException e){
            System.out.println("IOException in fileSize: "+e.getMessage());
            return 0;
        }
    }

    public ArrayList<Person> ReadInF(){   // read the info in file
        int size = fileSize();
        File file = new File("phoneBook.txt");
        ArrayList<Person> phoneBookArrayList = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))){
            reader.readLine();

            for(int counter=0 ; counter < size ; counter++ ){
                phoneBookArrayList.add( new Person(reader.readLine(),reader.readLine(),reader.readLine(), reader.readLine()));
            }
            return phoneBookArrayList;

        }catch (IOException e){
            System.out.println("IOException in file getPhoneNumber: "+e.getMessage());
            return null;
        }
    }



    public void RemoveinF(Person selectedPhoneBook){   // first read then remove
        int size = fileSize();
        ArrayList<Person> phoneBookArrayList = new ArrayList<>(ReadInF());
        ArrayList<Person> arrAfterEditing = new ArrayList<>();
        clearFile();
        for(int counter=0 ; counter <size ; counter++){
            if(! phoneBookArrayList.get(counter).getADDRESS().equals(selectedPhoneBook.getPHONENUMBER())){
                arrAfterEditing.add(phoneBookArrayList.get(counter));
            }
        }
        writingAll(size-1,arrAfterEditing);
    }

    public void writingAll(int size , ArrayList<Person> phoneNumberArr){ // write all info in arry list
        File file = new File("phoneBook.txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file,true))){
            for (int counter=0 ; counter < size ; counter++){
                writer.write("\n"+phoneNumberArr.get(counter).getFirstName());
                writer.write("\n"+phoneNumberArr.get(counter).getLastName());
                writer.write("\n"+phoneNumberArr.get(counter).getADDRESS());
                writer.write("\n"+phoneNumberArr.get(counter).getPHONENUMBER());
            }

        }catch (IOException e){
            System.out.println("IOException in file writingAll: "+e.getMessage());
        }
    }

    public void clearFile(){
        File file = new File("phoneBook.txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))){
            writer.write("");
        }catch (IOException e){
            System.out.println("IOException in file clearFile: "+e.getMessage());
        }
    }
}

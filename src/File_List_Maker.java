import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class File_List_Maker {
    // Put stuff here that has to have class level scope so it can be seen by all the methods
    private static ArrayList<String> lines = new ArrayList<>();
    final static String MENU_PROMPT = "Enter A - Add | C - Clear | D - Delete | I - Insert | L - Load | M - Move | Q - Quit | S - Save | V - View";
    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {

        String cmd = ""; // one of the legal commands

        /*
        Aa is for Add
        Dd is for Delete
        Ii is for Insert
        Vv is for View
        Qq is for Quit
         */

        //List Maker Class
        boolean done = false;

        do{
            //Display the current list
            showList();
            //display the menu
            showMenu();

            cmd = SafeInput.getRegExString(in, "Enter Menu choice", "[AaCcDdIiLlMmQqSsVv]").toUpperCase();

            switch (cmd){
                case "A":
                    System.out.println("You chose to add an item");
                    addItem();
                    break;
                case "D":
                    System.out.println("You chose to delete an item");
                    if(lines.size() == 0){
                        System.out.println("There are no items on the list");
                    }
                    else{
                        int itemNum = SafeInput.getRangedInt( in, "Enter the location to delete", 1, lines.size());
                        itemNum--;
                        String removedItem = lines.remove(itemNum);
                        System.out.println("Item removed: " + removedItem);
                    }
                    break;
                case "I":
                    System.out.println("You chose to insert an item");
                    int itemNum = SafeInput.getRangedInt( in, "Enter the location to insert[1 - " + lines.size() + "]", 1, lines.size());
                    itemNum--;
                    String item = SafeInput.getNonZeroLenString( in, "Enter the item to insert into the list: ");
                    lines.add(itemNum, item);
                    dirty = true;
                    break;
                case "V":
                    System.out.println("You chose to print an item");
                    showList();
                    break;
                case "Q":
                    if (dirty) {
                        boolean confirmQuit = SafeInput.getYNConfirmation(in, "You have unsaved changes. Quit anyway?");
                        if (!confirmQuit) break;
                    }
                    System.out.println("You chose to quit");
                    done = true;
                    break;
                case "S":
                    System.out.println("You chose to save the list");
                    try {
                        String fileName = SafeInput.getNonZeroLenString(in, "Enter the name of the file to save: ");
                        if (!fileName.endsWith(".txt")) fileName += ".txt";
                        saveFile(lines, fileName);
                        System.out.println("List saved!");
                        dirty = false; // mark as saved
                    } catch (IOException e) {
                        System.out.println("Error saving file: " + e.getMessage());
                    }
                    break;
                case "L":
                    if (dirty) {
                        boolean confirmLoad = SafeInput.getYNConfirmation(in, "You have unsaved changes. Load anyway?");
                        if (!confirmLoad) break;
                    }
                    try {
                        String fileName = SafeInput.getNonZeroLenString(in, "Enter the name of the file to load: ");
                        if (!fileName.endsWith(".txt")) fileName += ".txt";
                        lines = loadFile(fileName);
                        System.out.println("List loaded!");
                        dirty = false; // loaded fresh file
                    } catch (IOException e) {
                        System.out.println("Error loading file: " + e.getMessage());
                    }
                    break;

                case "C":
                    System.out.println("You chose to clear the list");
                    clearList();
                    break;
                case "M":
                    System.out.println("You chose to move an item");
                    moveItem();
                    break;
            }
        }
        while(!done);
    }

    private static void showList(){
        System.out.println("\n--------------------------------------------------------------");
        if(lines.size() == 0){
            System.out.println("The list is empty");
            return;
        }
        else{
            for(int l = 0; l < lines.size(); l++){
                System.out.printf("%2d %-75s\n", l + 1, lines.get(l));
            }
        }
        System.out.println("\n--------------------------------------------------------------");
    }
    private static void showMenu(){
        System.out.println("--------------------------------------------------------------");
        System.out.println(MENU_PROMPT);
        System.out.println("--------------------------------------------------------------");

    }
    private static void addItem(){
        String item = SafeInput.getNonZeroLenString(in, "Enter the item to add: ");
        lines.add(item);
        dirty = true;
    }
    private static void saveFile(ArrayList<String> list, String fileName) throws IOException {
        PrintWriter out = new PrintWriter(new FileWriter(fileName));
        for (String f : list){
            out.println(f);
        }
        out.close();
    }
    private static ArrayList<String> loadFile(String fileName) throws IOException {
        ArrayList<String> list = new ArrayList<>();
        Scanner fileScanner = new Scanner(new java.io.File(fileName));

        while (fileScanner.hasNextLine()) {
            list.add(fileScanner.nextLine());
        }

        fileScanner.close();
        return list;
    }

    private static void clearList(){
        lines.clear();
        System.out.println("List cleared");
        System.out.println("--------------------------------------------------------------");
        showList();
        System.out.println("--------------------------------------------------------------");
        dirty = true;
    }
    private static void moveItem(){
        int fromIndex = SafeInput.getRangedInt(in, "Enter the location to move[1 - " + lines.size() + "]", 1, lines.size());
        int toIndex = SafeInput.getRangedInt(in, "Enter the new position [1 - " + lines.size() + "]", 1, lines.size()) - 1;

        String item = lines.remove(fromIndex);
        lines.add(toIndex, item);

        showList();
        System.out.println("Moved item: " + item + " to position " + (toIndex));
        System.out.println("--------------------------------------------------------------");
        dirty = true;
    }
    private static boolean dirty = false; // tracks if list has unsaved changes

    }


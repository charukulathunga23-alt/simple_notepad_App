import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.io.*;



public class SimpleNotepad extends JFrame {

    private JTextArea  textArea;
    private JFileChooser fileChooser;
    private JLabel statusBar;

    public SimpleNotepad() {
        setTitle("Simple Notepad");
        setSize(600,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        textArea  = new JTextArea();
        add(new JScrollPane(textArea),BorderLayout.CENTER);

        fileChooser = new JFileChooser();

        statusBar = new JLabel("words: 0");
        add(statusBar,BorderLayout.SOUTH);

        textArea.getDocument().addDocumentListener(new DocumentListener(){
            public void changedUpdate(DocumentEvent e) {updateWordCount();}
            public void insertUpdate(DocumentEvent e) { updateWordCount();}
            public void removeUpdate(DocumentEvent e) { updateWordCount();}
        });



        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem newItem = new JMenuItem("New");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem exitItem = new JMenuItem("Exit");

        newItem.addActionListener(e->textArea.setText(""));
        exitItem.addActionListener(e -> System.exit(0));
        saveItem.addActionListener(e->saveFile());
        exitItem.addActionListener(e->System.exit(0));

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);


        JMenu editMenu = new JMenu("Edit");
        JMenuItem cutItem = new JMenuItem("Cut");
        JMenuItem copyItem = new JMenuItem("Copy");
        JMenuItem pasteItem = new JMenuItem("Paste");
        JMenuItem selectAllItem = new JMenuItem("Select All");


        cutItem.addActionListener(e->textArea.cut());
        copyItem.addActionListener(e->textArea.copy());
        pasteItem.addActionListener(e->textArea.paste());
        selectAllItem.addActionListener(e->textArea.selectAll());



        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);
        editMenu.addSeparator();
        editMenu.add(selectAllItem);


        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        setJMenuBar(menuBar);

    }

    private void updateWordCount(){
        String text = textArea.getText().trim();
        int words = text.isEmpty() ? 0: text.split("\\s+").length;
        statusBar.setText(" words: "+words);
    }

    private void openFile(){
        int option = fileChooser.showOpenDialog(this);
        if(option==JFileChooser.APPROVE_OPTION){
            File file = fileChooser.getSelectedFile();
            try(BufferedReader reader = new BufferedReader(new FileReader(file))){
                textArea.read(reader,null);
            }catch (IOException ex){
               JOptionPane.showMessageDialog(this,"Error opening file:" +ex.getMessage(),
                       "Error",JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void saveFile(){
        int option = fileChooser.showSaveDialog(this);
        if(option==JFileChooser.APPROVE_OPTION){
            File file = fileChooser.getSelectedFile();
            try( BufferedWriter writer = new BufferedWriter(new FileWriter(file))){
                textArea.write(writer);
                JOptionPane.showMessageDialog(this,"File saved successfully!",
                        "Success",JOptionPane.INFORMATION_MESSAGE);
            }catch (IOException ex){
                JOptionPane.showMessageDialog(this,"Error saving file:" +ex.getMessage(),
                        "Error",JOptionPane.ERROR_MESSAGE);
            }
        }

    }
    public static void main(String[] args) {
        new SimpleNotepad().setVisible(true);
    }
}

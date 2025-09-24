package steele;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;


public class DictionaryWindow {

	private JFrame frame;
	private JTextField wordInputField;
	private JButton addWord;
	private JButton findWord;
	private JButton displayDictionary;
	private JTextArea displayArea;
	private Dictionary dictionary;
	private JButton clearBtn;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DictionaryWindow window = new DictionaryWindow();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public DictionaryWindow() {
		dictionary = new Dictionary();
		initialize();
		createEvents();
	}
	
	public void createEvents() {
		addWord.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				displayArea.setText("");
				String word = wordInputField.getText().trim();
				if(!word.isEmpty()) {
					if(dictionary.checkWord(word)) {
						displayArea.setText("Word '" + word + "' already exists in the dictionary.\n");
						wordInputField.setText("");
						return;
					}
					dictionary.insertWordNode(word);
					displayArea.setText("Word '" + word + "' added to the dictionary.\n");
					wordInputField.setText("");
				} else {
					displayArea.setText("Please enter a valid word.\n");
				}
			}
		});
		findWord.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				displayArea.setText("");
				String word = wordInputField.getText().trim();
				if(!word.isEmpty()) {
					boolean found = dictionary.checkWord(word);
					if(found) {
						displayArea.setText("Word '" + word + "' found in the dictionary.\n");
					} else {
						displayArea.setText("Word '" + word + "' not found in the dictionary.\n");
					}
					wordInputField.setText("");
				} else {
					displayArea.setText("Please enter a valid word.\n");
				}
			}
		});
		displayDictionary.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				displayArea.setText("");
				String allWords = dictionary.toString();
				if(allWords.isEmpty()) {
					displayArea.setText("The dictionary is empty.\n");
				} else {
					displayArea.setText(allWords);
				}
				
			}
		});
		clearBtn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				displayArea.setText("");
				dictionary.clear();
				wordInputField.setText("");
				displayArea.setText("The dictionary has been cleared.\n");
			}
		});
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setSize(800, 650);
		frame.getContentPane().setBackground(Color.GRAY);
		frame.getContentPane().setLayout(null);
		
		JLabel wordLabel = new JLabel("Word: ");
		wordLabel.setHorizontalAlignment(SwingConstants.CENTER);
		wordLabel.setFont(new Font("Lucida Grande", Font.PLAIN, 24));
		wordLabel.setBounds(237, 61, 98, 30);
		frame.getContentPane().add(wordLabel);
		
		wordInputField = new JTextField();
		wordInputField.setFont(new Font("Lucida Grande", Font.PLAIN, 24));
		wordInputField.setBounds(386, 61, 280, 30);
		frame.getContentPane().add(wordInputField);
		wordInputField.setColumns(10);
		
		addWord = new JButton("Add Word");
		addWord.setFont(new Font("Lucida Grande", Font.PLAIN, 24));
		addWord.setBounds(336, 136, 141, 43);
		frame.getContentPane().add(addWord);
		
		findWord = new JButton("Find Word");
		findWord.setFont(new Font("Lucida Grande", Font.PLAIN, 24));
		findWord.setBounds(336, 180, 141, 43);
		frame.getContentPane().add(findWord);
		
		displayDictionary = new JButton("Display Dictionary");
		displayDictionary.setFont(new Font("Lucida Grande", Font.PLAIN, 24));
		displayDictionary.setBounds(294, 224, 231, 43);
		displayDictionary.setHorizontalAlignment(SwingConstants.CENTER);
		frame.getContentPane().add(displayDictionary);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(140, 325, 530, 203);
		frame.getContentPane().add(scrollPane);
		
		displayArea = new JTextArea();
		scrollPane.setViewportView(displayArea);
		
		clearBtn = new JButton("Clear");
		clearBtn.setFont(new Font("Lucida Grande", Font.PLAIN, 24));
		clearBtn.setBounds(336, 267, 141, 43);
		frame.getContentPane().add(clearBtn);
		frame.setTitle("Dictionary");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		Toolkit toolkit = Toolkit.getDefaultToolkit();
		
		Dimension screenSize = toolkit.getScreenSize();
		int x = (screenSize.width - frame.getWidth()) / 2;
		int y = (screenSize.height - frame.getHeight()) / 2;
		frame.setLocation(x, y);
		frame.setVisible(true);
	}

}

//GUI code sourced from: Kanemoto
//finished initial refactor 11/28-11/29 (midnight, boo)
//Display correctly... *displays*, just need to resize + get stuff to fill it so I can start coding displays

package game;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;

public class GameGUI extends JFrame {
	
	private JPanel contentPane;
	private static JTextArea BattleLog;
	private static JTextArea HoverTextDescription;
	private static JButton action1;
	private static JButton action2;
	private static JButton action3;
	private static JButton action4;
	private JTextField PlayerTeamInfo;
	private JTextField EnemyTeamInfo;
	private JTextArea PlayerUnitInfo;
	private JTextArea EnemyUnitInfo;
	private JButton menu1;
	private JButton menu2;
	private JButton menu3;
	private JButton SAVE;
	private JButton LOAD;
	private JButton CLOSE;
	int menuState=0;

	
	public static void main(String[] args) {
        //game.play();
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GameGUI frame = new GameGUI();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public GameGUI() {
		
		
		//updateSceneDisplay();
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 570, 510);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(128, 128, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
		BattleLog = new JTextArea();
		BattleLog.setBounds(10, 10, 120, 250);
		contentPane.add(BattleLog);
		
		JButton action1 = new JButton("move1");
		action1.setBounds(165, 290, 100, 80);
		action1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				updateSceneDisplay();
			}
		});
		contentPane.add(action1);
		
		JButton action2 = new JButton("move2");
		action2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				updateSceneDisplay();
			}
		});
		action2.setBounds(275, 290, 100, 80);
		contentPane.add(action2);
		
		action3 = new JButton("move3");
		action3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				
				updateSceneDisplay();
			}
		});
		action3.setBounds(165, 380, 100, 80);
		contentPane.add(action3);
		
		action4 = new JButton("move4");
		action4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

	            
				updateSceneDisplay();
			}
		});
		action4.setBounds(275, 380, 100, 80);
		contentPane.add(action4);

		
		PlayerTeamInfo = new JTextField();
		PlayerTeamInfo.setColumns(10);
		PlayerTeamInfo.setBounds(165, 230, 360, 30);
		contentPane.add(PlayerTeamInfo);
		
		EnemyTeamInfo = new JTextField();
		EnemyTeamInfo.setColumns(10);
		EnemyTeamInfo.setBounds(150, 10, 360, 30);
		contentPane.add(EnemyTeamInfo);
		
		PlayerUnitInfo = new JTextArea();
		PlayerUnitInfo.setWrapStyleWord(true);
		PlayerUnitInfo.setLineWrap(true);
		PlayerUnitInfo.setEditable(false);
		PlayerUnitInfo.setBounds(286, 145, 240, 80);
		contentPane.add(PlayerUnitInfo);
		
		EnemyUnitInfo = new JTextArea();
		EnemyUnitInfo.setWrapStyleWord(true);
		EnemyUnitInfo.setLineWrap(true);
		EnemyUnitInfo.setEditable(false);
		EnemyUnitInfo.setBounds(150, 45, 240, 80);
		contentPane.add(EnemyUnitInfo);
		
		HoverTextDescription = new JTextArea();
		HoverTextDescription.setText("hover for info");
		HoverTextDescription.setWrapStyleWord(true);
		HoverTextDescription.setLineWrap(true);
		HoverTextDescription.setEditable(false);
		HoverTextDescription.setBounds(395, 290, 130, 170);
		contentPane.add(HoverTextDescription);
		
		
		
		menu1 = new JButton("");
		menu1.setBounds(10, 290, 140, 40);
		contentPane.add(menu1);
		
		menu2 = new JButton("");
		menu2.setBounds(10, 335, 140, 40);
		contentPane.add(menu2);
		
		menu3 = new JButton("");
		menu3.setBounds(10, 380, 140, 40);
		contentPane.add(menu3);
		
		
		LOAD = new JButton("LOAD");
		LOAD.setBounds(91, 430, 60, 30);
		contentPane.add(LOAD);
		
		SAVE = new JButton("SAVE");
		SAVE.setBounds(10, 430, 60, 30);
		contentPane.add(SAVE);
		
		CLOSE = new JButton("");
		CLOSE.setToolTipText("EXIT GAME");
		CLOSE.setBackground(new Color(255, 0, 0));
		CLOSE.setOpaque(true);
		CLOSE.setBounds(530, 10, 15, 15);
		contentPane.add(CLOSE);
		
		
		updateSceneDisplay();
	}
	
	

	public void updateSceneDisplay() {
		//something to fill battle log in event handler
		//or battle engine?
		//idk consolidate it somehwere for race conditions
		//then also have to handle the active mon (in battle engine) and read it to here
		
	    
	    
	    //userInventory.setText(game.getPlayer().getInventoryText());

	    //btnChoice1.setText("<html>" + currentScence.getChoices().get(0).getText() + "</html>");
	    

	    //btnPickup.setVisible(scene.getItem() != null);
	}
}


//finished initial refactor 11/28-11/29 (midnight, boo)
//Display correctly... *displays*, just need to resize + get stuff to fill it so I can start coding displays

/*
Source: katkanemoto
Modified by: Zoey-V
Changes: massive refactor, used as template. Gutted out inventory/scene system, replaced with move and menu state machine.
*/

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
	private static boolean gameWon = false;
	private static boolean gameLost = false;
	private static String victoryText = "";
	/*
	private JButton SAVE;
	private JButton LOAD;
	private JButton CLOSE;
	*/
	public static void Win() {
		gameWon=true;
		victoryText = "YOU WIN!!";
	}
	public static void Lose() {
		gameLost=true;
		victoryText = "You Lost! Try again :^3";
	}
	
	private static int menuState=1;
	static private String combatLog="";
	
	public static void updateCombatLog(String text) {
		combatLog.concat(text+"\n");
	}
	
	public void initButton(int numba, JButton button, int[] bounds) {
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(!gameWon && !gameLost) {
					buttonAction(numba);
				}
				updateSceneDisplay();
			}
		});
		button.setBounds(bounds[0],bounds[1],bounds[2],bounds[3]);
		contentPane.add(button);
	}
	
	public void buttonAction(int numba){
		if(menuState == 1) {
			if(Player.ActiveUnit.getMoveIndex(numba) != null && Player.ActiveUnit.getMoveIndex(numba).getStamina() > 0) {
				EventHandler.addEvent(new CombatEvent(Player.ActiveUnit.getMoveIndex(numba).getMove(), Player.ActiveUnit.getUnitType().getSpeed(),Player.ActiveUnit, CombatHandler.getEnemyUnit()));     
				Player.ActiveUnit.getMoveIndex(numba).useStamina();
				
				CombatHandler.takeTurn();
			}
		}else if(menuState == 2) {
			if(Player.getTeamIndex(numba) != null && Player.getActiveUnitIndex() != numba) {
				Player.swapActiveUnit(numba);
				CombatHandler.takeTurn();
			}
		}
	}
	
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
		BattleLog.setLineWrap(true);
		BattleLog.setEditable(false);
		BattleLog.setBounds(10, 10, 120, 250);
		contentPane.add(BattleLog);
		
		
		action1 = new JButton("move1");
		initButton(0, action1, new int[] {165, 290, 100, 80});
		
		
		action2 = new JButton("move2");
		initButton(1, action2, new int[] {275, 290, 100, 80});
		
		action3 = new JButton("move3");
		initButton(2, action3, new int[] {165, 380, 100, 80});

		action4 = new JButton("move4");
		initButton(3, action4, new int[] {275, 380, 100, 80});

		
		PlayerTeamInfo = new JTextField();
		PlayerTeamInfo.setEditable(false);
		PlayerTeamInfo.setColumns(10);
		PlayerTeamInfo.setBounds(165, 230, 360, 30);
		contentPane.add(PlayerTeamInfo);
		
		EnemyTeamInfo = new JTextField();
		EnemyTeamInfo.setEditable(false);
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
		
		
		
		menu1 = new JButton("ACTION");
		menu1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				menuState = 1;
				updateSceneDisplay();
			}
		});
		menu1.setBounds(10, 290, 140, 40);
		contentPane.add(menu1);
		
		menu2 = new JButton("SWAP UNIT");
		menu2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				menuState = 2;
				updateSceneDisplay();
			}
		});
		menu2.setBounds(10, 335, 140, 40);
		contentPane.add(menu2);
		
		//menu3 = new JButton("");
		//menu3.setBounds(10, 380, 140, 40);
		//contentPane.add(menu3);
		
		/*
		LOAD = new JButton("LOAD");
		LOAD.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		LOAD.setBounds(91, 430, 60, 30);
		contentPane.add(LOAD);
		
		SAVE = new JButton("SAVE");
		SAVE.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		SAVE.setBounds(10, 430, 60, 30);
		contentPane.add(SAVE);
		*/
		
		/*
		CLOSE = new JButton("");
		CLOSE.setToolTipText("EXIT GAME");
		CLOSE.setBackground(new Color(255, 0, 0));
		CLOSE.setOpaque(true);
		CLOSE.setBounds(530, 10, 15, 15);
		contentPane.add(CLOSE);
		*/
		
		updateSceneDisplay();
	}
	
	

	public void updateSceneDisplay() {
		Player player = new Player();
		Unit playerUnit = Player.getActiveUnit();
		Unit enemyUnit = CombatHandler.getEnemyUnit();
		//menu states: 0 = main, 1 = move select, 2 = swap select, 3 = save/load popup
		//Title screen & save/load will be added when propper data handling for non-hardcoded encounters and teams is added
		//alongside accouterment functionalities.
		
		//battlelog not displaying properly. Will fix in next version.
		BattleLog.setText(combatLog);
		
		PlayerUnitInfo.setText(playerUnit.getUnitType().getName()+"\n"+playerUnit.getHealth()+"/"+playerUnit.getUnitType().getHealthMax());

		EnemyUnitInfo.setText(enemyUnit.getUnitType().getName()+"\n"+enemyUnit.getHealth()+"/"+enemyUnit.getUnitType().getHealthMax());
		
		PlayerTeamInfo.setText(Player.teamString());
		
		EnemyTeamInfo.setText(CombatHandler.teamString());
		
		
	    //name moves if menu has moves open
		if(menuState == 1) {
			if(playerUnit.getMoveIndex(0) != null) {
				action1.setText(playerUnit.getMoveIndex(0).getName());
			}else {
				action1.setText("");
			}
			
			if(playerUnit.getMoveIndex(1) != null) {
				action2.setText(playerUnit.getMoveIndex(1).getName());
			}else {
				action2.setText("");
			}
			
			if(playerUnit.getMoveIndex(2) != null) {
				action3.setText(playerUnit.getMoveIndex(2).getName());
			}else {
				action3.setText("");
			}
			
			if(playerUnit.getMoveIndex(3) != null) {
				action4.setText(playerUnit.getMoveIndex(3).getName());
			}else {
				action4.setText("");
			}
		}

		//if swapping, show available units
		if(menuState == 2) {
			if(Player.getTeamIndex(0) != null) {
				action1.setText(Player.getTeamIndex(0).getUnitType().getName());
			}else {
				action1.setText("");
			}
			
			if(Player.getTeamIndex(1) != null) {
				action2.setText(Player.getTeamIndex(1).getUnitType().getName());
			}else {
				action2.setText("");
			}
			
			if(Player.getTeamIndex(2) != null) {
				action3.setText(Player.getTeamIndex(2).getUnitType().getName());
			}else {
				action3.setText("");
			}
			
			if(Player.getTeamIndex(3) != null) {
				action4.setText(Player.getTeamIndex(3).getUnitType().getName());
			}else {
				action4.setText("");
			}
		}
		
		HoverTextDescription.setText(victoryText);
	}
}

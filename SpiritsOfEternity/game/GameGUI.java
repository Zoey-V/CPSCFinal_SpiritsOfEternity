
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
	private JButton menu3;
	private JButton SAVE;
	private JButton LOAD;
	private JButton CLOSE;
	int menuState=1;
	static private String combatLog;
	
	public static void updateCombatLog(String text) {
		combatLog.concat(text+"\n");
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
		BattleLog.setBounds(10, 10, 120, 250);
		contentPane.add(BattleLog);
		
		JButton action1 = new JButton("move1");
		action1.setBounds(165, 290, 100, 80);
		action1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(menuState == 1) {
					if(Player.ActiveUnit.getMoveIndex(1) != null && Player.ActiveUnit.getMoveIndex(1).getStamina() > 0) {
						EventHandler.addEvent(new CombatEvent(Player.ActiveUnit.getMoveIndex(1).getMove(), Player.ActiveUnit.getUnitType().getSpeed(),Player.ActiveUnit, CombatHandler.getEnemyUnit()));     
						Player.ActiveUnit.getMoveIndex(1).useStamina();
					}
				}else if(menuState ==2) {
					if(Player.getTeamIndex(1) != null && Player.getActiveUnitIndex() != 1) {
						Player.swapActiveUnit(1);
					}
				}
				
				updateSceneDisplay();
			}
		});
		contentPane.add(action1);
		
		JButton action2 = new JButton("move2");
		action2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(menuState == 1) {
					if(Player.ActiveUnit.getMoveIndex(2) != null && Player.ActiveUnit.getMoveIndex(2).getStamina() > 0) {
						EventHandler.addEvent(new CombatEvent(Player.ActiveUnit.getMoveIndex(2).getMove(), Player.ActiveUnit.getUnitType().getSpeed(),Player.ActiveUnit, CombatHandler.getEnemyUnit()));
						Player.ActiveUnit.getMoveIndex(2).useStamina();
					}
				}else if(menuState ==2) {
					if(Player.getTeamIndex(2) != null && Player.getActiveUnitIndex() != 2) {
						Player.swapActiveUnit(2);
					}
				}
				
				
				updateSceneDisplay();
			}
		});
		action2.setBounds(275, 290, 100, 80);
		contentPane.add(action2);
		
		action3 = new JButton("move3");
		action3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(menuState == 3) {
					if(Player.ActiveUnit.getMoveIndex(3) != null && Player.ActiveUnit.getMoveIndex(3).getStamina() > 0) {
						EventHandler.addEvent(new CombatEvent(Player.ActiveUnit.getMoveIndex(3).getMove(), Player.ActiveUnit.getUnitType().getSpeed(),Player.ActiveUnit, CombatHandler.getEnemyUnit()));
						Player.ActiveUnit.getMoveIndex(3).useStamina();
					}
				}else if(menuState ==2) {
					if(Player.getTeamIndex(3) != null && Player.getActiveUnitIndex() != 3) {
						Player.swapActiveUnit(3);
					}
				}
				
				updateSceneDisplay();
			}
		});
		action3.setBounds(165, 380, 100, 80);
		contentPane.add(action3);
		
		action4 = new JButton("move4");
		action4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if(menuState == 1) {
					if(Player.ActiveUnit.getMoveIndex(4) != null && Player.ActiveUnit.getMoveIndex(4).getStamina() > 0) {
						EventHandler.addEvent(new CombatEvent(Player.ActiveUnit.getMoveIndex(4).getMove(), Player.ActiveUnit.getUnitType().getSpeed(),Player.ActiveUnit, CombatHandler.getEnemyUnit()));
						Player.ActiveUnit.getMoveIndex(4).useStamina();
					}
				}else if(menuState ==2) {
					if(Player.getTeamIndex(4) != null && Player.getActiveUnitIndex() != 4) {
						Player.swapActiveUnit(4);
					}
				}
				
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
		Unit playerUnit = Player.getActiveUnit();
		Unit enemyUnit = CombatHandler.getEnemyUnit();
		//menu states: 0 = main, 1 = move select, 2 = swap select, 3 = save/load popup
		
		//something to fill battle log in event handler
		//or battle engine?
		//idk consolidate it somewhere for race conditions
		//then also have to handle the active mon (in battle engine) and read it to here
		
		BattleLog.setText(combatLog);
		
		PlayerUnitInfo.setText(playerUnit.getUnitType().getName()+"\n"+playerUnit.getHealth()+"/"+playerUnit.getUnitType().getHealthMax());

		EnemyUnitInfo.setText(enemyUnit.getUnitType().getName()+"\n"+enemyUnit.getHealth()+"/"+enemyUnit.getUnitType().getHealthMax());
		
		PlayerTeamInfo.setText(Player.teamString());
		
		EnemyTeamInfo.setText(CombatHandler.teamString());
		
		
	    //name moves if menu has moves open
		if(menuState == 1) {
			if(playerUnit.getMoveIndex(1) != null) {
				action1.setText(playerUnit.getMoveIndex(1).getName());
			}else {
				action1.setText("");
			}
			
			if(playerUnit.getMoveIndex(2) != null) {
				action2.setText(playerUnit.getMoveIndex(2).getName());
			}else {
				action2.setText("");
			}
			
			if(playerUnit.getMoveIndex(3) != null) {
				action3.setText(playerUnit.getMoveIndex(3).getName());
			}else {
				action3.setText("");
			}
			
			if(playerUnit.getMoveIndex(4) != null) {
				action4.setText(playerUnit.getMoveIndex(4).getName());
			}else {
				action4.setText("");
			}
		}

		//if swapping, show available units
		if(menuState == 2) {
			if(Player.getTeamIndex(1) != null) {
				action1.setText(Player.getTeamIndex(1).getUnitType().getName());
			}else {
				action1.setText("");
			}
			
			if(Player.getTeamIndex(2) != null) {
				action2.setText(Player.getTeamIndex(2).getUnitType().getName());
			}else {
				action2.setText("");
			}
			
			if(Player.getTeamIndex(3) != null) {
				action3.setText(Player.getTeamIndex(3).getUnitType().getName());
			}else {
				action3.setText("");
			}
			
			if(Player.getTeamIndex(4) != null) {
				action4.setText(Player.getTeamIndex(4).getUnitType().getName());
			}else {
				action4.setText("");
			}
		}
		
	}
}

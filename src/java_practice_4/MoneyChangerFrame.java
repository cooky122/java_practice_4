package java_practice_4;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MoneyChangerFrame extends JFrame {
    public MoneyChangerFrame() {
        setTitle("Money Changer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(new MyPanel());
        setSize(600, 300);
        setVisible(true);
    }

    class MyPanel extends JPanel {
        private int[] unit = {50000, 10000, 1000, 500, 100, 50, 10, 1};
        private String[] text = {"오만원", "만원", "천원", "500원", "100원", "50원", "10원", "1원"};
        private JTextField source;
        private JTextField[] tf = new JTextField[8];
        
        private JCheckBox[] checkBox = new JCheckBox[8];
        private JLabel remainSource = new JLabel("남은 금액: 0원");
        private JTextArea history = new JTextArea();
        private int count = 0;
        
        public MyPanel() {
            setBackground(Color.CYAN);
            setLayout(null);
            
            JLabel la = new JLabel("금액");
            la.setHorizontalAlignment(JLabel.RIGHT);
            la.setSize(50, 20);
            la.setLocation(20, 20);
            add(la);

            source = new JTextField(30);
            source.setSize(100, 20);
            source.setLocation(100, 20);
            add(source);

            JButton calcBtn = new JButton("계산");
            calcBtn.setSize(70, 20);
            calcBtn.setLocation(210, 20);
            add(calcBtn);

            for (int i = 0; i < text.length; i++) {
                la = new JLabel(text[i]);
                la.setHorizontalAlignment(JLabel.RIGHT);
                la.setSize(50, 20);
                la.setLocation(50, 50 + i * 20);
                add(la);

                tf[i] = new JTextField(30);
                tf[i].setHorizontalAlignment(JTextField.CENTER);
                tf[i].setSize(70, 20);
                tf[i].setLocation(120, 50 + i * 20);
                tf[i].setEditable(false);
                add(tf[i]);
                
                checkBox[i] = new JCheckBox("", true);
                checkBox[i].setSize(20, 20);
                checkBox[i].setLocation(210, 50 + i * 20);
                checkBox[i].setOpaque(false);
                add(checkBox[i]);
            }
            
            remainSource.setSize(250, 20);
            remainSource.setLocation(50, 230);
            add(remainSource);
            
            JLabel historyLabel = new JLabel("교환 내역");
            historyLabel.setSize(250, 20);
            historyLabel.setLocation(300, 20);
            add(historyLabel);

            history.setEditable(false);

            JScrollPane scrollPane = new JScrollPane(history);
            scrollPane.setSize(270, 200);
            scrollPane.setLocation(300, 50);
            add(scrollPane);
            
            JButton clearBtn = new JButton("초기화");
            clearBtn.setSize(70, 25);
            clearBtn.setLocation(500, 20);
            add(clearBtn);

            clearBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    history.setText("");
                    count = 0;
                }
            });
            
            calcBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {

                    String str = source.getText();

                    if (str.length() == 0)
                    	return;

                    int money = Integer.parseInt(str);
                    int originalMoney = money;
                    int res;

                    try {
                        money = Integer.parseInt(str);
                    }
                    catch(NumberFormatException ex) {
                        remainSource.setText("올바른 금액을 입력하세요.");
                        return;
                    }

                    if(money < 0) {
                        remainSource.setText("0 이상의 금액을 입력하세요.");
                        return;
                    }
                    
                    count++;
                    history.append("[" + count + "회차] " + originalMoney + "원\n");
                    
                    for (int i = 0; i < unit.length; i++) {
                        if(checkBox[i].isSelected()) {
                            res = money / unit[i];
                            tf[i].setText(Integer.toString(res));
                            
                            if(res > 0) {
                            	money = money % unit[i];
                            	
                                if(unit[i] >= 1000) {
                                    history.append(text[i] + " : " + res + "장\n");
                                }
                                else {
                                    history.append(text[i] + " : " + res + "개\n");
                                }
                            }
                        }
                        else {
                            tf[i].setText("0");
                        }
                    }
                    
                    remainSource.setText("남은 금액 : " + money + "원");
                    history.append("남은 금액 : " + money + "원\n");
                    history.append("-------------------------\n");
                    history.setCaretPosition(history.getDocument().getLength());
                }
            });
        }
    }

    public static void main(String[] args) {
        new MoneyChangerFrame();
    }
}
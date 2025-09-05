package calculator;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorApp extends JFrame implements ActionListener {
	//display field
	private JTextField display;

	//storing numbers
	private double first_num=0;
	private String operator;

	public CalculatorApp() {
		setTitle("calculator app");
		setSize(300,400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());


		//display at top
		display=new JTextField();
		display.setFont(new Font("Arial",Font.BOLD,24));
		display.setEditable(false);
		add(display,BorderLayout.NORTH);

		//panel for buttons
		JPanel buttonPanel=new JPanel();
		buttonPanel.setLayout(new GridLayout(4,4,5,5));

		//buttons
		String buttons[]= {
				"7","8","9","/",
				"4","5","6","*",
				"1","2","3","-",
				"0",".","=","+"

		};

		for(String text:buttons) {
			JButton btn=new JButton(text);
			btn.setFont(new Font("Arial", Font.BOLD, 20));
			btn.addActionListener(this);
			buttonPanel.add(btn);
		}
		add(buttonPanel, BorderLayout.CENTER);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String cmd=e.getActionCommand();

		if (cmd.matches("[0-9]") || cmd.equals(".")) {
			display.setText(display.getText()+cmd);
		}else if(cmd.matches("[+\\-*/]")) {
			first_num = Double.parseDouble(display.getText());
			operator = cmd;
			display.setText("");
		}
		else if (cmd.equals("=")) {
			double secondNum = Double.parseDouble(display.getText());
			double result = 0;

			switch (operator) {
			case "+": result = first_num + secondNum; break;
			case "-": result = first_num - secondNum; break;
			case "*": result = first_num * secondNum; break;
			case "/": 
				if (secondNum == 0) {
					JOptionPane.showMessageDialog(this, "Cannot divide by zero!");
					display.setText("");
					return;
				}
				result = first_num / secondNum; 
				break;
			}
			display.setText(String.valueOf(result));
			operator = "";
		}
	}
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			CalculatorApp cap=new CalculatorApp();
			cap.setVisible(true);
		});
	}	
}

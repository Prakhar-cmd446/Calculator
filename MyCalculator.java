import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class MyCalculator implements ActionListener {
	JFrame f1;
	JButton[] nbtn = new JButton[10];
	JTextField t1;
	JButton btnplus, btnmul, btndivide, btnminus, btnzero;
	JButton btndel, btnexit, btndec, btneq;
	JPanel panel;
	Font ff1 = new Font("Ink.Free", Font.BOLD, 30);
	double num1, num2, res;
	char opr;

	public MyCalculator() {
		f1 = new JFrame();
		f1.setSize(420, 490);
		f1.setTitle("Calculator");
		f1.setResizable(false);
		f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f1.getContentPane().setBackground(new Color(0,0,0));

		f1.setLayout(null);

		t1 = new JTextField();
		t1.setBounds(50, 25, 300, 50);
		t1.setBackground(new Color(0, 0, 0));
		t1.setForeground(new Color(225, 155, 26));
		t1.setFont(ff1);
		f1.add(t1);

		panel = new JPanel();
		panel.setBounds(50, 100, 300, 300);
		f1.add(panel);
		panel.setBackground(Color.GRAY);
		panel.setLayout(new GridLayout(4, 4));

		for (int i = 1; i < 10; i++) {
			nbtn[i] = new JButton(String.valueOf(i));
			nbtn[i].addActionListener(this);
			nbtn[i].setFont(ff1);
			nbtn[i].setBackground(new Color(0, 0, 0));
			nbtn[i].setForeground(new Color(225, 155, 26));

		}
		btnplus = new JButton("+");
		btnplus.setFont(ff1);
		btnplus.setBackground(new Color(0, 0, 0));
		btnplus.setForeground(new Color(225, 155, 26));

		btnminus = new JButton("-");
		btnminus.setFont(ff1);
		btnminus.setBackground(new Color(0, 0, 0));
		btnminus.setForeground(new Color(225, 155, 26));

		btndivide = new JButton("/");
		btndivide.setFont(ff1);
		btndivide.setBackground(new Color(0, 0, 0));
		btndivide.setForeground(new Color(225, 155, 26));

		btnmul = new JButton("*");
		btnmul.setFont(ff1);
		btnmul.setBackground(new Color(0, 0, 0));
		btnmul.setForeground(new Color(225, 155, 26));

		btndec = new JButton(".");
		btndec.setFont(ff1);
		btndec.setBackground(new Color(0, 0, 0));
		btndec.setForeground(new Color(225, 155, 26));

		btneq = new JButton("=");
		btneq.setFont(ff1);
		btneq.setBackground(new Color(0, 0, 0));
		btneq.setForeground(new Color(225, 155, 26));

		nbtn[0] = new JButton("0");
		nbtn[0].setFont(ff1);
		nbtn[0].addActionListener(this);
		nbtn[0].setBackground(new Color(0, 0, 0));
		nbtn[0].setForeground(new Color(225, 155, 26));

		panel.add(nbtn[1]);
		panel.add(nbtn[2]);
		panel.add(nbtn[3]);
		panel.add(btnplus);

		panel.add(nbtn[4]);
		panel.add(nbtn[5]);
		panel.add(nbtn[6]);
		panel.add(btnminus);

		panel.add(nbtn[7]);
		panel.add(nbtn[8]);
		panel.add(nbtn[9]);
		panel.add(btnmul);

		panel.add(btndec);
		panel.add(btneq);
		panel.add(nbtn[0]);

		btndel = new JButton("CLEAR");
		btndel.setBackground(new Color(0, 0, 0));
		btndel.setForeground(new Color(225, 155, 26));

		btnexit = new JButton("EXIT");
		btnexit.setBackground(new Color(0, 0, 0));
		btnexit.setForeground(new Color(225, 155, 26));

		btndel.setBounds(50, 410, 100, 40);
		btnexit.setBounds(150, 410, 100, 40);
		f1.add(btnexit);
		panel.add(btndel);

		btnplus.addActionListener(this);
		btnminus.addActionListener(this);
		btndivide.addActionListener(this);
		btnmul.addActionListener(this);
		btneq.addActionListener(this);
		btndec.addActionListener(this);
		btnexit.addActionListener(this);
		btndel.addActionListener(this);

		f1.setVisible(true);

	}

	public void actionPerformed(ActionEvent e) {

		for (int i = 0; i < 10; i++) {
			if (e.getSource() == nbtn[i])
				t1.setText(t1.getText().concat(String.valueOf(i)));

		}
		if (e.getSource() == btndec) {
			t1.setText(t1.getText().concat("."));

		}
		if (e.getSource() == btnplus) {
			num1 = Double.parseDouble(t1.getText());
			opr = '+';
			t1.setText("");

		}
		if (e.getSource() == btnmul) {
			num1 = Double.parseDouble(t1.getText());
			opr = '*';
			t1.setText("");

		}
		if (e.getSource() == btnminus) {
			num1 = Double.parseDouble(t1.getText());
			opr = '-';
			t1.setText("");

		}
		if (e.getSource() == btndivide) {
			num1 = Double.parseDouble(t1.getText());
			opr = '/';
			t1.setText("");

		}
		if (e.getSource() == btnexit) {
			System.exit(0);
		}
		if (e.getSource() == btndel) {
			t1.setText("");
		}
		if (e.getSource() == btneq) {
			num2 = Double.parseDouble(t1.getText());
			switch (opr) {
				case '+':
					res = num1 + num2;
					t1.setText("" + res);
					break;
				case '-':
					res = num1 - num2;
					t1.setText("" + res);
					break;
				case '*':
					res = num1 * num2;
					t1.setText("" + res);
					break;
				case '/':
					res = num1 / num2;
					t1.setText("" + res);
					break;

			}

		}
	}

	public static void main(String ar[]) {
		new MyCalculator();		
	}
}
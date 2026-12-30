package view;

import model.Payment;
import javax.swing.JPanel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class OrderSalesChart extends JPanel {

    private List<Payment> sales = new ArrayList<>();

    public OrderSalesChart() {
        setBackground(Color.WHITE);
    }

    public void setSales(List<Payment> sales) {
        this.sales = new ArrayList<>(sales);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(Color.BLACK);
        g2.drawString("Sales by Order", 20, 25);

        if (sales.isEmpty()) {
            g2.drawString("No paid orders available yet.", 20, 60);
            g2.dispose();
            return;
        }

        double maxSales = 0;

        for (Payment payment : sales) {
            maxSales = Math.max(maxSales, payment.getAmount());
        }

        int left = 65;
        int top = 50;
        int bottom = 65;

        int chartWidth = getWidth() - left - 20;
        int chartHeight = getHeight() - top - bottom;

        g2.setColor(Color.GRAY);
        g2.drawLine(left, top, left, top + chartHeight);
        g2.drawLine(left, top + chartHeight,
                left + chartWidth, top + chartHeight);

        int gap = 15;
        int barWidth = Math.max(12,
                Math.min(45, (chartWidth - gap * sales.size())
                        / sales.size()));

        int totalWidth = sales.size() * barWidth
                + (sales.size() - 1) * gap;

        int startX = left + Math.max(0,
                (chartWidth - totalWidth) / 2);

        for (int i = 0; i < sales.size(); i++) {

            Payment payment = sales.get(i);

            int barHeight = maxSales == 0 ? 0
                    : (int) ((payment.getAmount() / maxSales)
                    * (chartHeight - 30));

            int x = startX + i * (barWidth + gap);
            int y = top + chartHeight - barHeight;

            g2.setColor(new Color(51, 153, 255));
            g2.fillRoundRect(x, y, barWidth, barHeight, 8, 8);

            g2.setColor(Color.BLACK);
            g2.drawString(String.valueOf(payment.getOrderId()),
                    x, top + chartHeight + 20);

            g2.drawString(String.format("%.0f", payment.getAmount()),
                    x - 5, Math.max(top + 12, y - 5));
        }

        g2.drawString("Order ID", left, getHeight() - 15);

        g2.dispose();
    }
}
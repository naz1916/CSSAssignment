package com.gabriel.draw;

import com.gabriel.draw.view.DrawingView;
import com.gabriel.draw.controller.DrawingController;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.drawfx.service.AppService;
import com.gabriel.draw.service.DrawingAppService;

import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {
        AppService appService = new DrawingAppService();
        JFrame frame = new JFrame("DrawPad");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        // Drawing panel
        DrawingView drawingView = new DrawingView(appService);
        new DrawingController(appService, drawingView);

        // Buttons
        JButton lineButton = new JButton("Line");
        JButton rectButton = new JButton("Rectangle");
        JButton ellipseButton = new JButton("Ellipse");

        lineButton.setBackground(Color.GREEN);
        lineButton.setForeground(Color.WHITE);
        rectButton.setBackground(Color.BLUE);
        rectButton.setForeground(Color.WHITE);
        ellipseButton.setBackground(Color.RED);
        ellipseButton.setForeground(Color.WHITE);

        lineButton.addActionListener(e -> appService.setShapeMode(ShapeMode.Line));
        rectButton.addActionListener(e -> appService.setShapeMode(ShapeMode.Rectangle));
        ellipseButton.addActionListener(e -> appService.setShapeMode(ShapeMode.Ellipse));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(lineButton);
        buttonPanel.add(rectButton);
        buttonPanel.add(ellipseButton);

        frame.setLayout(new BorderLayout());
        frame.add(buttonPanel, BorderLayout.NORTH);
        frame.add(drawingView, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}

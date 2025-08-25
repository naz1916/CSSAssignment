package com.gabriel.draw.view;

import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.AppService;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class DrawingView extends JPanel {
    private final AppService appService;
    private final List<Shape> shapes = new ArrayList<>();
    private Shape currentShape;

    public DrawingView(AppService appService) {
        this.appService = appService;
    }

    public void setCurrentShape(Shape shape) {
        this.currentShape = shape;
        repaint();
    }

    public void addShape(Shape shape) {
        shapes.add(shape);
        currentShape = null;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Shape s : shapes) {
            s.getRendererService().render(g, s, false);
        }

        if (currentShape != null) {
            currentShape.getRendererService().render(g, currentShape, true);
        }
    }
}


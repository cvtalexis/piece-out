package main.modele.figures;

import main.modele.figures.TranslationDecorator.Direction;

public class SymmetryDecorator extends FigureDecorator {
    public enum SymmetryAxis {
        HORIZONTAL, VERTICAL;

        public static void symmetryAxisAfterRotation(SymmetryAxis axis, SymmetryDecorator figure) {
            switch (axis) {
                case HORIZONTAL:
                    figure.axis = VERTICAL;
                    break;
                case VERTICAL:
                    figure.axis = HORIZONTAL;
                    break;
            }
        }

    }

    private SymmetryAxis axis;

    public SymmetryDecorator(FigureInterface decoratedFigure, SymmetryAxis axis) {
        super(decoratedFigure);
        this.axis = axis;

        decoratedFigure.prev = this;
        this.sui = decoratedFigure;

        System.out.println("SymmetryDecorator created ( " + this + " ) : " + this.sui + " - " + this.prev);
    }

    @Override
    public void applySymmetry() {
        int[][] oldShape = getShape();
        int h = oldShape.length;
        int w = oldShape[0].length;
        int[][] newShape = new int[h][w];

        if (axis == SymmetryAxis.HORIZONTAL) {
            for (int i = 0; i < h; i++) {
                for (int j = 0; j < w; j++) {
                    newShape[i][j] = oldShape[h - i - 1][j];
                }
            }
        } else if (axis == SymmetryAxis.VERTICAL) {
            for (int i = 0; i < h; i++) {
                for (int j = 0; j < w; j++) {
                    newShape[i][j] = oldShape[i][w - j - 1];
                }
            }
        }

        setShape(newShape);
    }

    public SymmetryAxis getSymmetryAxis(){
        return axis;
    }

    public void setSymmetryAxis(SymmetryAxis axis){
        this.axis = axis;
    }

    
}

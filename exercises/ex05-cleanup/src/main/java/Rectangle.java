/**
 * Rectangle class.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Sets the width and height of this rectangle.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area of this rectangle.
   *
   * @return the area of this rectangle.
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the amount to scale the rectangle
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compares if this rectangle is larger than hte other rectangle.
   *
   * @param other the rectangle being compared to
   * @return if this rectangle is bigger than other rectangle
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}

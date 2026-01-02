package SOLID.ISP;

interface IAreaCalculator {
    double calculateArea();
}

interface IVolumeCalculator {
    double calculateVolume();
}

class Square implements IAreaCalculator {
    @Override
    public double calculateArea() {
      return 2.0;
    }
}

    class Cube implements IAreaCalculator, IVolumeCalculator {
        @Override
        public double calculateArea() {
            return 3.0;
        }
        @Override
        public double calculateVolume() {
            return 6.0;
        }
}

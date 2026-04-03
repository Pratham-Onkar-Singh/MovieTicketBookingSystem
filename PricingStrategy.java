interface PricingStrategy {
  double getPrice(Seat seat, Show show);
}
package guru.springframework.cruddemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderPaymentCoordinator {

    private final OrderService orderService;
    private final PaymentService paymentService;

    @Autowired
    public OrderPaymentCoordinator(OrderService orderService,
                                   PaymentService paymentService) {
        this.orderService = orderService;
        this.paymentService = paymentService;
    }

    public void placeOrderWithPayment(Long orderId) {
        paymentService.processPayment(orderId);
        orderService.updateOrderStatus(orderId, "PAID");
    }
}

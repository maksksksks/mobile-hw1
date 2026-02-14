package orders

/**
 * Returns a human-readable description of the order status.
 * Use a `when` expression on [order].status:
 *   - Created  -> "Order {id} is new"
 *   - Paid     -> "Order {id} is paid"
 *   - Cancelled -> "Order {id} is cancelled: {reason}"
 */
fun processOrder(order: Order): String {
    // TODO: use when to return the appropriate string
    val s: String
    when (order.status) {
        OrderStatus.Created -> { s = "Order ${order.id} is new" }
        OrderStatus.Paid -> { s = "Order ${order.id} is paid" }
        else -> {
            val status = order.status as OrderStatus.Cancelled
            s = "Order ${order.id} is cancelled: ${status.reason}"
        }
    }
    return s
}

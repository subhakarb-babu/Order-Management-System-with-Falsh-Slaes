/**
 * Ordering module: orders, the order state machine and its status history.
 *
 * <p>Owns the PostgreSQL schema {@code ordering}. Other modules must not query
 * this schema directly; they go through this module's public service API.
 */
package com.flashsale.oms.ordering;

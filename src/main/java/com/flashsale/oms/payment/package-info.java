/**
 * Payment module: mock payment gateway, payment attempts and refunds.
 *
 * <p>Owns the PostgreSQL schema {@code payment}. Other modules must not query
 * this schema directly; they go through this module's public service API.
 */
package com.flashsale.oms.payment;

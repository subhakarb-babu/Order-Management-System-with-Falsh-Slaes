/**
 * Auth module: users, registration, login, JWT issuing.
 *
 * <p>Owns the PostgreSQL schema {@code auth}. Other modules must not query
 * this schema directly; they go through this module's public service API.
 */
package com.flashsale.oms.auth;

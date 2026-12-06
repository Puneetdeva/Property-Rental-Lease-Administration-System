DROP DATABASE IF EXISTS property_rental_db;
CREATE DATABASE property_rental_db;
USE property_rental_db;

CREATE TABLE property (
    property_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    property_code VARCHAR(50) NOT NULL UNIQUE,
    property_name VARCHAR(150) NOT NULL,
    property_type VARCHAR(50) NOT NULL,
    address VARCHAR(255) NOT NULL,
    city VARCHAR(100) NOT NULL,
    manager_name VARCHAR(100) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE
) ENGINE=InnoDB;

CREATE TABLE rental_unit (
    unit_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    property_id BIGINT NOT NULL,
    unit_number VARCHAR(50) NOT NULL,
    floor INT NOT NULL,
    bedrooms INT NOT NULL,
    monthly_rent DECIMAL(10, 2) NOT NULL,
    unit_status VARCHAR(30) NOT NULL DEFAULT 'Vacant',
    CONSTRAINT fk_unit_property FOREIGN KEY (property_id) REFERENCES property(property_id),
    CONSTRAINT uq_property_unit UNIQUE (property_id, unit_number)
) ENGINE=InnoDB;

CREATE TABLE tenant (
    tenant_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tenant_code VARCHAR(50) NOT NULL UNIQUE,
    full_name VARCHAR(150) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    current_address VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE lease (
    lease_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    lease_number VARCHAR(50) NOT NULL UNIQUE,
    unit_id BIGINT NOT NULL,
    tenant_id BIGINT NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    monthly_rent DECIMAL(10, 2) NOT NULL,
    deposit_amount DECIMAL(10, 2) NOT NULL,
    lease_status VARCHAR(30) NOT NULL DEFAULT 'Active',
    CONSTRAINT fk_lease_unit FOREIGN KEY (unit_id) REFERENCES rental_unit(unit_id),
    CONSTRAINT fk_lease_tenant FOREIGN KEY (tenant_id) REFERENCES tenant(tenant_id)
) ENGINE=InnoDB;

CREATE TABLE maintenance_request (
    request_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    unit_id BIGINT NOT NULL,
    tenant_id BIGINT NOT NULL,
    request_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    issue_category VARCHAR(100) NOT NULL,
    description TEXT NOT NULL,
    priority VARCHAR(30) NOT NULL DEFAULT 'Medium',
    status VARCHAR(30) NOT NULL DEFAULT 'Open',
    resolution_notes TEXT,
    CONSTRAINT fk_maint_unit FOREIGN KEY (unit_id) REFERENCES rental_unit(unit_id),
    CONSTRAINT fk_maint_tenant FOREIGN KEY (tenant_id) REFERENCES tenant(tenant_id)
) ENGINE=InnoDB;


// SPDX-License-Identifier: MIT
pragma solidity ^0.8.0;

/**
 * @title PetroChainEscrow
 * @dev Escrow contract for PetroChain supply chain management.
 * Handles the logic for funding, transit, and delivery of shipments.
 */
contract PetroChainEscrow {
    
    enum State { Created, Funded, InTransit, Delivered, Completed }

    struct Shipment {
        address buyer;
        address seller;
        address transporter;
        uint256 price;
        State currentState;
        bool isValue; // To check if shipment exists
    }

    mapping(uint256 => Shipment) public shipments;
    uint256 public shipmentCount;

    event PriceLogged(uint256 indexed shipmentId, uint256 price);
    event StatusChanged(uint256 indexed shipmentId, State newState);

    /**
     * @dev Creates a new shipment deal.
     * @param _seller The refinery address.
     * @param _transporter The transporter address.
     * @param _price The price of the shipment in wei.
     */
    function createShipment(address _seller, address _transporter, uint256 _price) public returns (uint256) {
        shipmentCount++;
        shipments[shipmentCount] = Shipment({
            buyer: msg.sender,
            seller: _seller,
            transporter: _transporter,
            price: _price,
            currentState: State.Created,
            isValue: true
        });

        emit PriceLogged(shipmentCount, _price);
        emit StatusChanged(shipmentCount, State.Created);
        
        return shipmentCount;
    }

    /**
     * @dev Buyer locks the payment for the shipment.
     * @param _shipmentId The ID of the shipment.
     */
    function fundShipment(uint256 _shipmentId) public payable {
        Shipment storage shipment = shipments[_shipmentId];
        
        require(shipment.isValue, "Shipment does not exist");
        require(msg.sender == shipment.buyer, "Only buyer can fund");
        require(shipment.currentState == State.Created, "Shipment already funded or in progress");
        require(msg.value == shipment.price, "Incorrect funding amount");

        shipment.currentState = State.Funded;
        emit StatusChanged(_shipmentId, State.Funded);
    }
}

// SPDX-License-Identifier: Apache-2.0
pragma solidity ^0.6.10;

interface IRegistry {
    function get(bytes32 key) external view returns (address, bool);
}

contract Entry {
    address public owner;
    IRegistry public registry;

    event Invoked(bytes32 indexed key, address indexed target, bytes4 method);

    modifier onlyOwner() {
        require(msg.sender == owner, "only owner");
        _;
    }

    constructor(address registryAddr) public {
        owner = msg.sender;
        registry = IRegistry(registryAddr);
    }

    function setRegistry(address registryAddr) external onlyOwner {
        registry = IRegistry(registryAddr);
    }

    function invoke(bytes32 key, bytes4 method, bytes calldata data) external returns (bytes memory) {
        (address target, bool active) = registry.get(key);
        require(active, "biz not active");
        require(target != address(0), "target empty");
        bytes memory payload = abi.encodePacked(method, data);
        (bool ok, bytes memory ret) = target.call(payload);
        require(ok, "call failed");
        emit Invoked(key, target, method);
        return ret;
    }

    function query(bytes32 key, bytes4 method, bytes calldata data) external view returns (bytes memory) {
        (address target, bool active) = registry.get(key);
        require(active, "biz not active");
        require(target != address(0), "target empty");
        bytes memory payload = abi.encodePacked(method, data);
        (bool ok, bytes memory ret) = target.staticcall(payload);
        require(ok, "call failed");
        return ret;
    }
}

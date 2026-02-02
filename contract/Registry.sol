// SPDX-License-Identifier: Apache-2.0
pragma solidity ^0.6.10;

contract Registry {
    address public owner;

    struct BizInfo {
        address contractAddr;
        bool active;
    }

    mapping(bytes32 => BizInfo) private bizMap;

    event Registered(bytes32 indexed key, address indexed contractAddr, bool active);
    event StatusChanged(bytes32 indexed key, bool active);

    modifier onlyOwner() {
        require(msg.sender == owner, "only owner");
        _;
    }

    constructor() public {
        owner = msg.sender;
    }

    function register(bytes32 key, address contractAddr, bool active) external onlyOwner {
        require(contractAddr != address(0), "addr is zero");
        bizMap[key] = BizInfo(contractAddr, active);
        emit Registered(key, contractAddr, active);
    }

    function setActive(bytes32 key, bool active) external onlyOwner {
        bizMap[key].active = active;
        emit StatusChanged(key, active);
    }

    function get(bytes32 key) external view returns (address, bool) {
        BizInfo memory info = bizMap[key];
        return (info.contractAddr, info.active);
    }
}

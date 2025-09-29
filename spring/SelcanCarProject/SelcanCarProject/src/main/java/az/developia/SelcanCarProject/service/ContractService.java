package az.developia.SelcanCarProject.service;

import org.springframework.stereotype.Service;
import az.developia.SelcanCarProject.request.CarContractAddRequest;
import az.developia.SelcanCarProject.response.ContractResponse;

@Service
public class ContractService {

    public ContractResponse add(CarContractAddRequest req) {
        ContractResponse resp = new ContractResponse();
        resp.setLength(req.getLength());
        return resp;
    }
}

package Budget_Management.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import Budget_Management.dto.IncomeRequest;
import Budget_Management.entity.Income;
import Budget_Management.entity.User;
import Budget_Management.repository.IncomeRepository;
import Budget_Management.repository.UserRepository;

@Service
public class IncomeService {
    public final IncomeRepository incomeRepository;
        public final UserRepository userRepository;


    public IncomeService(IncomeRepository incomeRepository, UserRepository userRepository){
        this.incomeRepository = incomeRepository;
        this.userRepository = userRepository;
    }

    public Income createIncome(IncomeRequest request){
        User user = userRepository.findById(request.user_id())
        .orElseThrow(() -> new RuntimeException("User not found"));

        Income income = new Income(
            user,
            request.source(),
            request.amount(),
            request.received_on()
        );

        return incomeRepository.save(income);

    }

    public Page<Income> getIncomeByUser(Long userId, int page, int size){
        Pageable pageable = PageRequest.of(page, size);

        return incomeRepository.findByUser_Id(userId, pageable);
    }


    public Income getIncomeById(Long id){
        Income income = incomeRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Income not founf"));

        return income;
    }

    public Income updateIncome(Long id, IncomeRequest request) {
    Income income = incomeRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Income not found"));

    User user = userRepository.findById(request.user_id())
        .orElseThrow(() -> new RuntimeException("User not found"));

    income.setUser(user);
    income.setAmount(request.amount());

    return incomeRepository.save(income);
}

public void deleteIncome(Long id) {
    Income income = incomeRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Income not found"));

    incomeRepository.delete(income);
}

}

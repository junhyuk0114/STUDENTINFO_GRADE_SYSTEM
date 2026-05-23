package com.grade.pjt.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.grade.pjt.dao.ScoreDAO;
import com.grade.pjt.model.ScoreVO;

/**
 * 성적 관련 비즈니스 로직을 처리하는 Service
 */
@Service
public class ScoreService {

    @Autowired
    private ScoreDAO scoreDAO;

    /**
     * 성적 정보를 등록합니다.
     */
    public boolean registerScore(ScoreVO score) {
        int result = scoreDAO.insertScore(score);
        return result > 0;
    }

    /**
     * 전체 성적 목록을 가져옵니다.
     */
    public List<ScoreVO> getAllScores() {
        return scoreDAO.selectAllScores();
    }
}

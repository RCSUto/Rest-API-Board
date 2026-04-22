package com.example.demo.service;

import com.example.demo.dto.BoardDTO;
import com.example.demo.entity.BoardEntity;
import com.example.demo.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardRepository boardRepository;

    public Long save(BoardDTO dto) {
        return boardRepository.save(BoardEntity.toSaveEntity(dto)).getId();
    }

    public List<BoardDTO> findAll() {
        return boardRepository.findAll().stream()
                .map(entity -> new BoardDTO(
                        entity.getId(),
                        entity.getBoardTitle(),
                        entity.getBoardWriter(),
                        entity.getBoardPass(),
                        entity.getBoardContents()
                ))
                .collect(Collectors.toList());
    }

    public BoardDTO findById(Long id) {
        BoardEntity entity = boardRepository.findById(id).orElseThrow();
        return new BoardDTO(
                entity.getId(),
                entity.getBoardTitle(),
                entity.getBoardWriter(),
                entity.getBoardPass(),
                entity.getBoardContents()
        );
    }

    public void update(BoardDTO dto) {
        boardRepository.save(BoardEntity.toUpdateEntity(dto));
    }

    public void delete(Long id) {
        boardRepository.deleteById(id);
    }
}

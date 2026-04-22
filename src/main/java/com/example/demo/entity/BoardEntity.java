package com.example.demo.entity;

import com.example.demo.dto.BoardDTO;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BoardEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String boardTitle;
    private String boardWriter;
    private String boardPass;

    @Column(length = 1000)
    private String boardContents;

    public static BoardEntity toSaveEntity(BoardDTO dto) {
        return BoardEntity.builder()
                .boardTitle(dto.getBoardTitle())
                .boardWriter(dto.getBoardWriter())
                .boardPass(dto.getBoardPass())
                .boardContents(dto.getBoardContents())
                .build();
    }

    public static BoardEntity toUpdateEntity(BoardDTO dto) {
        return BoardEntity.builder()
                .id(dto.getId())
                .boardTitle(dto.getBoardTitle())
                .boardWriter(dto.getBoardWriter())
                .boardPass(dto.getBoardPass())
                .boardContents(dto.getBoardContents())
                .build();
    }
}

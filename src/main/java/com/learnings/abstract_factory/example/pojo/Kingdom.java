package com.learnings.abstract_factory.example.pojo;

import com.learnings.abstract_factory.example.factory.ElfKingdomFactory;
import com.learnings.abstract_factory.example.factory.KingdomFactory;
import com.learnings.abstract_factory.example.factory.OrcKingdomFactory;
import lombok.Getter;
import lombok.Setter;
import lombok.SneakyThrows;

@Getter
@Setter
public class Kingdom {

    private Castle castle;
    private King king;
    private Army army;

    public static class FactoryMaker{
        public enum KingdomType{
            ELF,
            ORC
        }

        public static KingdomFactory makeFactory(KingdomType type){
            return switch (type){
                case ELF -> new ElfKingdomFactory();
                case ORC -> new OrcKingdomFactory();
            };
        }
    }
}

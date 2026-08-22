package com.academia.academia_api.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import java.util.Map;
import java.util.HashMap;
import org.springframework.validation.FieldError;


@RestControllerAdvice
public class GlobalExceptionHandler {
   @ExceptionHandler(MethodArgumentNotValidException.class)
   @ResponseStatus(HttpStatus.BAD_REQUEST)

   public Map<String, String> tratarErrosDeValidacao(MethodArgumentNotValidException ex){
       Map<String, String> erros = new HashMap<>();
       for (FieldError erro : ex.getBindingResult().getFieldErrors()){
           erros.put(erro.getField(), erro.getDefaultMessage());
         }
        return erros;
    }
    
        @ExceptionHandler(RecursoNaoEncontradoException.class)
        @ResponseStatus(HttpStatus.NOT_FOUND)
        public ErroResposta naoEncontrado(RecursoNaoEncontradoException ex){
           ErroResposta erroResposta = new ErroResposta(HttpStatus.NOT_FOUND.value(),ex.getMessage());
           return erroResposta;     
   }  

       @ExceptionHandler(DadosInconsistentesException.class)
       @ResponseStatus(HttpStatus.BAD_REQUEST)
       public ErroResposta dadosInconsistentes(DadosInconsistentesException ex){
          ErroResposta erroRespostaDi = new ErroResposta(HttpStatus.BAD_REQUEST.value(),ex.getMessage());
          return erroRespostaDi;
       }

       @ExceptionHandler(RequisicaoInvalidaException.class)
       @ResponseStatus(HttpStatus.BAD_REQUEST)
       public ErroResposta requisicaoInvalida(RequisicaoInvalidaException ex){
         ErroResposta erroRespostaRi = new ErroResposta(HttpStatus.BAD_REQUEST.value(),ex.getMessage());
         return erroRespostaRi;
       }
}

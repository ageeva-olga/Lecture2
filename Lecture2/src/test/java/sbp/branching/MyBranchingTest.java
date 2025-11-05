package sbp.branching;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import sbp.common.Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

public class MyBranchingTest {


    /**
     * Тест должен содержать mock на объект {@link Utils} (реализация неизвестна)
     * Необходимо проверить результат выполнения метода в зависимости от возможных реализаций {@link Utils}
     * @return - большее из значений или 0, если Utils#utilFunc2 вернёт true;
     */
    @Test
    public void maxInt_UtilFuncIsTrue_Test()
    {
        final int i1 = 2;
        final int i2 = 3;

        Utils utilsMock = Mockito.mock(Utils.class);
        Mockito.when(utilsMock.utilFunc1(anyString())).thenReturn(false);

        Mockito.when(utilsMock.utilFunc2()).thenReturn(true);

        MyBranching myBranching = new MyBranching(utilsMock);
        int res = myBranching.maxInt(i1, i2);

        assertEquals(0, res);
    }

    @Test
    public void maxInt_UtilFuncIsFalse_Test()
    {
        final int i1 = 2;
        final int i2 = 3;

        Utils utilsMock = Mockito.mock(Utils.class);
        Mockito.when(utilsMock.utilFunc1(anyString())).thenReturn(false);

        Mockito.when(utilsMock.utilFunc2()).thenReturn(false);

        MyBranching myBranching = new MyBranching(utilsMock);
        int res = myBranching.maxInt(i1, i2);

        assertEquals(3, res);
    }

    /**
     * Тест должен содержать mock на объект {@link Utils} (реализация неизвестна)
     * Необходимо проверить результат выполнения метода в зависимости от возможных реализаций {@link Utils}
     * @return - true, если Utils#utilFunc2() возвращает true
     */
    @Test
    public void ifElseExample_UtilFuncIsFalse_Test()
    {
        Utils utilsMock = Mockito.mock(Utils.class);
        Mockito.when(utilsMock.utilFunc2()).thenReturn(false);

        MyBranching myBranching = new MyBranching(utilsMock);
        boolean res = myBranching.ifElseExample();

        assertEquals(false, res);
    }

    @Test
    public void ifElseExample_UtilFuncIsTrue_Test()
    {
        Utils utilsMock = Mockito.mock(Utils.class);
        Mockito.when(utilsMock.utilFunc2()).thenReturn(true);

        MyBranching myBranching = new MyBranching(utilsMock);
        boolean res = myBranching.ifElseExample();

        assertEquals(true, res);
    }

    /**
     * На этот метод необходимо написать unit-тест
     * Тест должен содержать mock на объект {@link Utils} (реализация неизвестна)
     * Необходимо проверить выполнение Utils#utilFunc1 и Utils#utilFunc2 при входящем i = 0
     * Необходимо проверить выполнение Utils#utilFunc1 и Utils#utilFunc2 при входящем i = 1
     * Необходимо проверить выполнение Utils#utilFunc1 и Utils#utilFunc2 при входящем i = 2
     * Можно сделать все проверки одним тестом, но лучше под каждую проверку завести отдельно тест
     */

    @Test
    public void switchExample_iIsZero_Test()
    {
        Utils utilsMock = Mockito.mock(Utils.class);
        Mockito.when(utilsMock.utilFunc2()).thenReturn(true);

        MyBranching myBranching = new MyBranching(utilsMock);
        myBranching.switchExample(0);

        verify(utilsMock).utilFunc2();
        verify(utilsMock).utilFunc1("abc2");
        verifyNoMoreInteractions(utilsMock);
    }

    @Test
    public void switchExample_iIs1_Test()
    {
        Utils utilsMock = Mockito.mock(Utils.class);
        MyBranching myBranching = new MyBranching(utilsMock);

        myBranching.switchExample(1);
        verify(utilsMock).utilFunc1("abc");
        verify(utilsMock).utilFunc2();
        verifyNoMoreInteractions(utilsMock);
    }

    @Test
    public void switchExample_iIs2_Test()
    {
        Utils utilsMock = Mockito.mock(Utils.class);
        MyBranching myBranching = new MyBranching(utilsMock);

        myBranching.switchExample(2);
        verify(utilsMock).utilFunc2();
        verifyNoMoreInteractions(utilsMock);
    }
}

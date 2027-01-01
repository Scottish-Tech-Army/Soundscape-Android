---
title: Notas de lançamento
layout: page
nav_order: 5
has_toc: false
lang: pt
permalink: /release-notes.html
machine-translated: true
---

# Notas de lançamento

O Soundscape 2.0 é uma versão importante e está agora em produção no Android.
A principal
alteração é que o Soundscape passa a ter algo de útil a dizer quando viaja de carro, autocarro ou
comboio, e não apenas quando anda a pé. Há também muito trabalho de menor dimensão sobre a forma
como os locais são descritos, vinte e um novos idiomas e uma longa lista de correções.

As notas de versões anteriores estão na página
[Notas de lançamento da 1.x]({{ "/v1.0-release-notes.html" | relative_url }}).

## Alterações na 2.0.135

Estas são as alterações desde a versão de produção anterior, a 2.0.120.

* **O Soundscape avisa-o ao abrir se a localização não estiver a funcionar**, e explica porque não
  consegue dizer o que está à sua volta: por exemplo, porque não tem autorização para usar a sua
  localização ou porque a localização está desligada no telemóvel. O aviso é lido pelo seu leitor de
  ecrã ou, se não usar nenhum, dito pelo Soundscape. No iPhone, também o avisa se os avisos sonoros
  forem parar quando bloquear o telemóvel.
* **Um novo ecrã *Resolução de problemas* no menu principal** mostra se o Soundscape tem as
  permissões e as definições do telemóvel de que precisa; toque num item que não esteja bem para o
  corrigir. O ecrã também mostra a precisão da sua localização, reproduz uma mensagem de teste para
  verificar o som e inclui *Contactar o apoio ao cliente*. *Repor as definições para os valores
  predefinidos* está agora aqui, em vez de nas *Definições*.
* **Quando anda a pé, o Soundscape diz em que direção segue pela rua à sua frente**, por exemplo, *À
  frente, Moor Road, a caminhar em direção a norte*.
* **Os locais são descritos com mais precisão.** Um pub já não é descrito como *Loja de bebidas
  alcoólicas*, nem um posto de carregamento como *Posto de combustível*. São descritos muitos mais
  tipos de locais, como salas de fuga e cacifos de encomendas, e os portões, as passagens sobre
  vedações e as barreiras têm nomes mais claros.
* **As quintas são anunciadas.** Em estradas menores, o Soundscape informa-o das quintas com nome
  quando passa por elas num veículo. Uma quinta sem nome chama-se agora *Quinta*, tanto quando anda
  a pé como em *Em Meu Redor* e *À Minha Frente*.
* **Uma nova definição, *Modo de direções***, que substitui o *Modo de direções relativas*. A
  predefinição, *Pontos cardeais*, funciona como antes: *Em Meu Redor*, *À Minha Frente* e *Marcos
  nas Proximidades* indicam pontos cardeais, e os anúncios automáticos usam esquerda, direita e em
  frente. Se escolher *Mostrador do relógio*, *Graus* ou *Esquerda/Direita*, isso passa agora a
  aplicar-se também a *Em Meu Redor*, *À Minha Frente* e *Marcos nas Proximidades*, além dos
  anúncios automáticos. A direção em que se desloca é sempre indicada como ponto cardeal.
* **Voltam três sons da aplicação Soundscape original**: um som quando o Soundscape arranca ou
  acorda, um som quando silencia o sinal e um som antes de o Soundscape lhe dizer que rua tem à
  frente ou ao longo de que rua se desloca.
* ***A Minha Localização* diz um número de porta ou um local próximo a partir da sua direção**, em
  vez de a partir de onde está, para que ouça de que lado fica.
* ***A Minha Localização* responde mais depressa** quando a ligação à Internet é lenta e o telemóvel
  já conhece a morada.
* **Correções do sinal.** Um sinal que tinha ficado em silêncio volta a ouvir-se quando tira o
  silêncio, ou depois de uma chamada ou de uma troca de auscultadores. Um novo sinal ou percurso
  começa sempre sem silêncio, mesmo que tenha silenciado o anterior. Premir rapidamente seguinte ou
  anterior durante um percurso já não deixa a tocar o sinal errado, e *Parar Sinal* a partir de um
  atalho ou de um assistente de voz passa também a retirar o sinal do ecrã inicial.
* **No Android, os avisos já não são cortados antes do fim** quando um telefone sobrecarregado
  demora a gerar a voz. Isto também podia impedir que o aviso seguinte fosse dito.
* **No Android, um aviso já não se perde** quando o telemóvel acabou de fechar o motor de voz para
  libertar memória e consegue reiniciá-lo rapidamente.
* **No Android, os avisos já não param durante minutos** quando o motor de voz do telemóvel não
  começa a falar.
* No Android, foi corrigida uma falha que podia ocorrer quando os auscultadores ou outro dispositivo
  de áudio se desligavam.
* No iPhone, abrir as *Definições* já não faz a aplicação falhar depois de ter alterado aí alguns
  interruptores.
* ***Marco criado* e *Rota criada* voltam a ser ditos em voz alta** quando guarda um marco ou uma rota.
* **A pesquisa de uma morada mostra primeiro o resultado mais próximo**, quando várias localidades
  têm a mesma morada.
* **Nomes de locais.** Um local é designado pelo nome no seu idioma, depois pelo nome em inglês se o
  seu idioma se escrever em letras latinas e, caso contrário, pelo nome local. Já não são usadas
  grafias em letras latinas geradas automaticamente.
* **Os mapas offline podem ser partilhados com outras pessoas**, que os podem instalar sem
  transferir nada. Consulte [Partilhar mapas offline](#sharing-offline-maps) para saber quando é
  útil e como se faz.
* **Os detalhes de um mapa offline mostram a data em que foi criado**, para que possa comparar o
  mapa do seu telefone com o mais recente.
* **Os mapas offline indicam o que abrangem**: uma cidade e arredores, um estado ou província
  inteiros, ou um país inteiro. Alguns, como o Quebeque e Nova Iorque, têm o mesmo nome de uma
  cidade que fica dentro deles.
* **Os avisos e os nomes de locais estão mais claros na maioria dos idiomas**, com muitas correções
  de gramática e redação. A maioria foi feita com IA e não foi verificada por um falante nativo, por
  isso diga-nos tudo o que soar mal através de *Contactar o apoio ao cliente*.

### Partilhar mapas offline {#sharing-offline-maps}

Com um mapa offline, o Soundscape funciona sem ligação à Internet. Até agora, cada pessoa tinha de
transferir o seu. Agora, uma pessoa pode transferir um mapa e passá-lo a outras, o que é útil
quando:

* alguém não consegue transferir mapas porque a ligação é lenta ou pouco fiável, ou porque não
  consegue aceder ao nosso servidor
* os dados móveis são caros ou limitados: um mapa pode ser enviado diretamente para um telefone
  próximo sem gastar dados
* um grupo vai ao mesmo local e só uma pessoa precisa de transferir o mapa.

Para passar um mapa transferido a outra pessoa, abra *Mapas offline*, selecione o mapa e depois
selecione *Partilhar mapa offline*. Os ficheiros de mapas são muitas vezes demasiado grandes para
e-mail, mas podem ser enviados em muitas aplicações de mensagens ou diretamente para um telefone
próximo. Nos telefones Android, *Guardar uma cópia* guarda o ficheiro onde escolher, por exemplo
numa pen USB.

Para enviar um mapa para um telefone próximo, utilize o Quick Share no Android ou o AirDrop no
iPhone. No iPhone, também pode guardar o mapa na aplicação Ficheiros a partir das opções de
partilha.

Se não conseguir transferir um mapa offline, alguém que consiga pode enviar-lhe o ficheiro do mapa,
por exemplo numa aplicação de mensagens. Para o instalar, abra *Mapas offline*, selecione *Importar
mapa offline a partir de ficheiro* e escolha o ficheiro.

Também pode abrir o ficheiro com o Soundscape diretamente a partir da aplicação em que o recebeu. Os
mapas podem ser partilhados entre Android e iPhone, mas ambas as pessoas precisam desta versão do
Soundscape ou de uma posterior.

## Alterações entre a 2.0.95 e a 2.0.120

Corrigimos vários problemas comunicados desde a 2.0.95, e os avisos estão mais fiáveis e os
endereços mais precisos:

* Os avisos a pé começam mais cedo depois de sair do autocarro ou do carro, e o Soundscape
  apercebe-se mais depressa de que o comboio saiu da estação.
* Os avisos de cruzamentos estão mais claros e precisos, também quando caminha num passeio mapeado
  separadamente da estrada. Dois cruzamentos a poucos metros um do outro que levam ao mesmo sítio
  são agora anunciados apenas uma vez.
* O Soundscape avisa quando uma via termina num portão que não consegue atravessar.
* Os caminhos à volta das estações são mais bem descritos, por exemplo *Caminho para a plataforma*,
  e os caminhos partilhados, como os caminhos de sirga junto aos canais, são anunciados quando entra
  neles, em vez de serem tratados como o passeio de uma estrada.
* *A Minha Localização* já não fica em silêncio com uma ligação de rede fraca.
* Foi corrigido um problema ao transferir mapas offline.
* As ruas de um cruzamento são sempre descritas por ordem, da esquerda para a direita.
* Os números de porta são encontrados com mais fiabilidade quando o endereço escreve a rua de forma
  diferente do mapa, por exemplo com ou sem acentos ou de forma abreviada.
* Os rios cartografados como uma superfície de água são designados pelo nome do rio.
* Foi acrescentado o lituano, e muitas traduções descrevem agora corretamente uma linha ferroviária
  ou de elétrico sem nome, em vez de nomearem o comboio ou o elétrico.

Algumas coisas funcionam de forma um pouco diferente. O Soundscape pode agora usar o contador de
passos do telemóvel para saber quando está a andar, pelo que se apercebe mais cedo de que saiu de um
veículo ou parou; ao abrir esta versão pela primeira vez ser-lhe-á pedida uma nova permissão,
*Atividade física* (*Movimento e fitness* no iPhone). As vozes estão agora agrupadas por idioma,
tocar numa reproduz uma amostra e escolher *Automático* utiliza a voz predefinida do seu idioma. A
opção de menu *Partilhar a gravação de viagens* desapareceu: com *Ativar a gravação de viagens*
ligado, *Contactar o apoio ao cliente* pergunta se pretende incluir o seu percurso gravado, que
agora abrange sempre a última hora. Pode voltar a escolher o idioma da aplicação nas *Definições*.
No iPhone, a configuração pede agora logo de início o acesso à localização e a nova autorização, e
explica como permitir o acesso à localização *Sempre*, de que o Soundscape precisa para continuar a
funcionar no seu bolso.

## Novidades da versão 2.0

* **Anúncios durante viagens de carro, autocarro ou comboio.** O Soundscape reconhece quando se
  desloca a maior velocidade e descreve a sua viagem em vez do que o rodeia imediatamente.
* **Aviso ao atravessar cursos de água e linhas férreas.** Rios, canais, rias e linhas de caminho de
  ferro são anunciados quando os atravessa, tanto a pé como em viagem.
* **Escolha quanto o Soundscape lhe diz.** A nova definição *Detalhe dos Avisos* torna o Soundscape
  mais discreto em locais movimentados, e *Locais a Anunciar* permite escolher de que tipos de locais
  quer ouvir falar. Pode mudar o detalhe com os botões dos auscultadores enquanto caminha.
* **Saiba a que distância está o próximo cruzamento.** Os cruzamentos são anunciados a uma distância
  constante à medida que se aproxima, e o aviso diz agora a que distância fica o passeio do outro
  lado.
* **Procure um tipo de local, ou coordenadas.** Procure «farmácia» ou «paragem de autocarro» para
  encontrar as mais próximas, seja qual for o nome, ou cole coordenadas, uma ligação de mapa ou um
  Plus Code.
* **Botões separados para Marcos e Rotas.** O ecrã *Marcos e Rotas* e os seus dois separadores foram
  divididos num ecrã *Marcos* e num ecrã *Rotas*, cada um com o seu próprio botão no ecrã principal.
  O ecrã Marcos tem um botão *Novo* para guardar a sua localização atual ou um local nas
  proximidades.
* **Abra um local noutra aplicação de mapas**, como o Google Maps, a partir dos detalhes da
  localização ou das listas.
* **Mais informação sobre o sinal no ecrã principal.** Mostra agora a distância e a direção, e tem
  ações do leitor de ecrã para anunciar o sinal, saber mais sobre ele ou guardá-lo como marco.
* **Melhores moradas e nomes de locais.** Os locais sem morada própria passam a receber a rua e a
  zona onde se encontram, os números de porta são associados ao lado correto da rua e as paragens de
  autocarro na Grã-Bretanha usam os nomes oficiais.
* **Vinte e um novos idiomas**, num total de 47. Este site de documentação também está traduzido.
* **Reativar ao sair.** Quando suspende o Soundscape, o novo botão *Reativar ao sair* coloca-o em
  Modo de Pausa, e ele reativa-se sozinho quando sai do local.
* **Distâncias mais curtas e naturais**, com unidades maiores quando se desloca depressa.
* **Uma saída mais rápida.** *Sair do Soundscape* está agora no topo do menu principal.
* **Melhorias nos mapas offline**, incluindo a atualização de um mapa já transferido e um mapa das
  regiões disponíveis neste site.
* **Muito trabalho de acessibilidade** com o TalkBack, sobretudo nos ecrãs iniciais.
* **Muitíssimas correções de falhas e de estabilidade.**

Foi **removido** o controlo por voz na versão 2.0. Consulte [Elementos
removidos](#things-that-have-been-removed) mais abaixo para saber o que fazer em alternativa.

---

## Com mais detalhe

### Viajar de carro, autocarro ou comboio

Esta é a maior novidade para quem já utiliza a aplicação. Antes, o Soundscape tinha muito pouco a
dizer assim que entrava num veículo: continuava a descrever o que o rodeava de imediato, o que a
velocidade elevada significava um fluxo de coisas por que já tinha passado.

O Soundscape repara agora que se desloca mais depressa do que a passo e altera o que lhe comunica.
Não há nada para ativar e tudo regressa ao normal por si assim que abranda ou sai e segue a pé.

Durante a viagem irá ouvir:

* **Onde está**, de tempos a tempos: a estrada em que segue e a direção que leva, por exemplo «A
  seguir para norte pela M8». As estradas com número são anunciadas pelo número e o Soundscape não
  volta a anunciar a mesma estrada sempre que muda o nome da rua. Uma estrada só é anunciada depois de a percorrer durante uma curta distância, para que uma série de mudanças de direção num bairro residencial não traga um aviso a cada esquina.
* **Vilas e cidades** para onde se dirige, com a distância, bem como aquelas de que se afasta ou por
  que simplesmente passa.
* **Nós e saídas de autoestrada** quando os alcança. Apenas os da faixa de rodagem em que circula — não os de uma estrada por onde passa perto, nem os do outro sentido da autoestrada.
* **Grandes pontos de referência** por que passa, como parques, hospitais, estádios e centros
  comerciais.
* **Paragens de autocarro, elétrico e comboio** por que passa. O Soundscape menciona apenas as
  paragens do seu lado da estrada, uma vez que as do lado oposto servem o sentido contrário.
* **Rios, canais e linhas férreas que atravessa.**
* **Túneis**, o que explica sobretudo por que motivo o Soundscape vai ficar em silêncio: lá dentro
  não há sinal de GPS.

Num **comboio**, o Soundscape percebe que segue numa linha férrea e não numa estrada, e indica-lhe
por que localidades passa e que distância percorreu desde a última estação. Perceber isto é mais
difícil do que parece, porque autoestradas e linhas férreas são muitas vezes construídas lado a lado
ao longo de quilómetros, pelo que boa parte do trabalho desta versão consistiu em não confundir uma
com a outra.

Os anúncios habituais para quem anda a pé — lojas próximas, atravessamentos e assim por diante — são
propositadamente retidos durante a viagem, e as distâncias a que as coisas são anunciadas foram
bastante alargadas, para que saiba delas antes de já as ter ultrapassado.

### Cruzamentos

A pergunta mais frequente sobre os avisos de cruzamentos era a que distância fica realmente o
cruzamento. O Soundscape diz-lhe agora: «Cruzamento a 30 metros de distância». A distância é medida
até à beira do passeio da rua que vai atravessar, e não até ao centro do cruzamento, porque é aí que
realmente para.

O aviso também chega num ponto mais constante. Antes podia chegar a 45 metros ou a 10 metros, sem
nada que permitisse distinguir um do outro. Agora espera até o cruzamento estar a cerca de 30 metros,
para que a distância signifique mais ou menos o mesmo de cada vez.

### Atravessar cursos de água e linhas férreas

O Soundscape avisa-o agora quando atravessa um rio, um canal, uma ria, uma baía ou uma linha de
caminho de ferro. Funciona tanto a pé como em viagem e abrange tanto passar por baixo como por cima,
pelo que uma passagem pedonal superior e um túnel pedonal são ambos descritos.

### Escolher quanto o Soundscape lhe diz

O que mais ouvimos sobre o Soundscape é que fala demasiado em locais movimentados como o centro de
uma cidade. A secção *Gerir Avisos* das *Definições* tem agora três definições em vez da antiga lista
de interruptores:

* **Detalhe dos Avisos** pode ser Silencioso, Essencial, Simplificado ou Detalhado. *Detalhado* é o
  que o Soundscape sempre fez, e é o ponto de partida. *Simplificado* deixa de fora caminhos
  secundários e vias de serviço e repete-se menos. *Essencial* anuncia apenas ruas, cruzamentos e
  pontos de referência. *Silencioso* não faz avisos automáticos, enquanto os sinais, os percursos e
  os botões do ecrã principal continuam a funcionar. Substitui o antigo interruptor *Permitir
  Avisos*: se o tinha desligado, vai encontrar o Detalhe dos Avisos em Silencioso. Os níveis também se aplicam quando viaja: *Simplificado* anuncia com menos frequência a estrada em que está, e *Essencial* nomeia apenas as estradas principais e numeradas e omite as paragens de autocarro.
* **Ruas e Cruzamentos** liga ou desliga os avisos sobre cruzamentos e sobre a rua onde está.
* **Locais a Anunciar** é uma lista para assinalar: Tudo, Pontos de Referência, Transportes Públicos,
  Gastronomia, Mercearias e Lojas de Conveniência, Bancos e Caixas Multibanco ou Nenhum Local.
  Assinale quantos quiser, por exemplo pontos de referência e paragens de autocarro. Os seus marcos
  são sempre anunciados.

O nível de detalhe certo muda enquanto caminha, por isso não precisa de ir às Definições para o
alterar. Ao carregar em *Anterior* nos auscultadores, o Detalhe dos Avisos desce um nível de cada
vez, de Detalhado para Simplificado, Essencial e Silencioso, e depois volta a Detalhado. O novo nível é
dito de cada vez. Funciona nos dois modos dos controlos multimédia, e por isso os botões dos
auscultadores mudaram um pouco:

* No *Modo Original*, *Seguinte* anuncia agora *Em Meu Redor* quando não há nenhum percurso em
  curso, e *A Minha Localização* já não está nos botões. Durante um percurso, *Seguinte* e
  *Anterior* continuam a passar de um ponto de passagem para o outro.
* No modo *Menu de Áudio*, *Anterior* já não recua no menu. *Seguinte* continua a percorrê-lo e
  *Reproduzir/Pausa* continua a selecionar. Os marcos e percursos do menu aparecem agora por ordem
  alfabética, e depois de iniciar um o menu volta ao início em vez de o deixar a meio da lista.

### Pesquisa

A barra de pesquisa percebe agora mais do que nomes de locais:

* **Tipos de local.** Procure «farmácia», «casa de banho», «multibanco» e assim por diante, na sua
  língua, e o Soundscape lista os locais mais próximos desse tipo, seja qual for o nome. Os locais
  sem nome, como a maioria das casas de banho e dos bancos de jardim, aparecem pelo que são, com o
  respetivo endereço.
* **Coordenadas, ligações de mapas e Plus Codes.** Cole um par de números, graus e minutos, uma
  ligação do Google Maps, do Apple Maps ou do OpenStreetMap, ou um Plus Code, e o Soundscape dá-lhe
  esse ponto exato. Um simples par de números pode ler-se nos dois sentidos, por isso quando ambos
  fazem sentido são-lhe propostos os dois, o mais próximo primeiro.
* **Pesquisa sem ligação.** A pesquisa procura agora sempre também nos mapas transferidos, além da
  internet, e encontra assim muitos mais locais sem nome. Se pesquisar sem ligação à internet e não
  tiver um mapa offline do sítio onde está, o Soundscape avisa-o em vez de simplesmente não encontrar
  nada.

### Abrir um local noutra aplicação

Os detalhes da localização têm um novo botão, **Abrir numa aplicação de mapas**, que lista as
aplicações de mapas e de navegação do seu telemóvel. Assinale *Usar sempre esta aplicação* e o botão
passa a dizer, por exemplo, *Abrir em Google Maps*, abrindo-a de imediato; um toque longo volta a
mostrar a lista. As listas *Locais nas Proximidades* e *Marcos* também têm as ações do leitor de
ecrã *Abrir em…* e *Partilhar*.

### Marcos e Rotas

Os marcos e as rotas partilhavam um único ecrã, *Marcos e Rotas*, com um separador para cada um, e
era fácil perder a noção de em que separador se estava. Agora são dois ecrãs separados, cada um com
o seu próprio botão no ecrã principal: *Marcos* e *Rotas*, logo abaixo de *Locais nas Proximidades*.

Cada ecrã tem um botão *Novo* no canto superior direito. No ecrã Rotas, cria uma rota, como antes.
No ecrã Marcos, é novo: mostra *Localização Atual* e as categorias de *Locais nas Proximidades*,
para que possa guardar um marco sem ter de voltar primeiro ao ecrã principal para encontrar o local.
Os leitores de ecrã anunciam estes botões como *Novo Marco* e *Nova Rota*.

### O sinal e os marcos

* O sinal no ecrã principal mostra agora a sua **distância e direção**, e um leitor de ecrã lê-o, por
  exemplo, como «Sinal em Milngavie Library, 390 metros, sudeste». Os percursos mostram da mesma forma
  a distância até ao ponto de passagem atual.
* O sinal tem três **ações do leitor de ecrã**: *Anunciar Sinal* diz onde está, *Mais Informações*
  acrescenta o endereço e *Adicionar aos Marcos* guarda-o.
* Voltou a ser possível **mover um marco** arrastando o mapa no ecrã *Editar Marco*.

### Melhores moradas e nomes de locais

Foi dedicado muito trabalho a que o Soundscape descreva os locais como uma pessoa o faria:

* Os locais sem morada própria passam a ser descritos pela rua e pela zona onde se encontram, em vez
  de ficarem vagos.
* Os números de porta são associados ao lado correto da rua. Antes, uma morada podia ser indicada a
  partir do passeio oposto.
* A morada de um local já não repete o nome do próprio local.
* As paragens de autocarro na Grã-Bretanha usam os nomes oficiais dos transportes públicos, em geral
  os que constam dos horários e do poste da paragem.
* Os caminhos sem nome que acompanham um rio ou um canal passam a ter o nome do curso de água que
  seguem.
* Caminhos e estradas sem nome são descritos de forma mais sensata e as palavras utilizadas estão
  devidamente traduzidas, em vez de surgirem em inglês.

### Idiomas

Na versão 2.0 foram acrescentados vinte e um novos idiomas: árabe, bengali, búlgaro, catalão, croata,
checo, hauçá, húngaro, indonésio, coreano, lituano, marata, sérvio, eslovaco, esloveno, suaíli, tâmil,
telugu, tailandês, urdu e vietnamita. Todos estes idiomas estão em fase alfa e gostaríamos muito de
receber comentários sobre a sua exatidão. No total, o Soundscape está agora disponível em 47 idiomas
e este site de documentação também foi traduzido.

O árabe egípcio foi integrado no árabe e o luganda foi retirado, pois nenhum deles tinha texto
traduzido suficiente para ser útil.

As traduções são um trabalho comunitário e agradecemos a sua ajuda, ou as suas correções sempre que
algo se leia mal. Qualquer cadeia de texto pode ser melhorada em
<https://hosted.weblate.org/projects/soundscape-android/androidkmp/>.

### Modo de Suspensão

O Modo de Suspensão tem um novo botão, ***Reativar ao sair***. Ao escolhê-lo, o Soundscape passa ao
Modo de Pausa: fica em silêncio até sair da zona e depois reativa-se sozinho, o que é útil quando
chega a algum lado e quer silêncio até voltar a partir.

### Distâncias e voz

As distâncias faladas foram encurtadas e tornadas mais naturais, e o Soundscape passa agora a
unidades maiores quando se desloca depressa: milhas ou quilómetros em vez de uma longa contagem em
pés ou metros. Cada idioma decide por si como dizer uma distância fracionária, algo que antes estava
forçado a um padrão de feitio inglês.

### Mapas offline

Os mapas offline chegaram com a versão 1.0 e têm vindo a ser melhorados:

* Um mapa já transferido pode agora ser atualizado no lugar quando existe uma versão mais recente, a
  partir do ecrã de detalhes do extrato.
* Os mapas que não podem ser usados — por exemplo, uma transferência danificada — são agora
  claramente assinalados, em vez de falharem em silêncio.
* As transferências são mais fiáveis e o ecrã mostra o que está a acontecer enquanto a lista de
  mapas disponíveis é obtida, em vez de um indicador de carregamento em ecrã inteiro.
* Uma transferência concluída só aparece como concluída quando está realmente pronta a usar.
* Existe um [mapa das regiões disponíveis]({{ "/users/help-offline-map-extracts.html" | relative_url }})
  neste site.

### Acessibilidade

Foi feito muitíssimo trabalho sobre o comportamento dos leitores de ecrã, sobretudo nos ecrãs
iniciais, onde antes o foco saltava para o sítio errado. Outras melhorias incluem uma melhor leitura
de tamanhos de ficheiro e números decimais, indicações corretas do tipo «toque duas vezes para...»
em idiomas que colocam o verbo no fim, e sugestões sensatas onde não existia nenhuma.

### Menus e navegação

* **Sair do Soundscape** é agora o primeiro item do menu principal, em vez de estar mais abaixo.
* O menu principal já não deixa ver uma faixa do ecrã de um dos lados, que dava a quem usa leitor de
  ecrã uma área adicional confusa para tocar.
* O gesto de retroceder do sistema já não salta um nível quando percorre categorias em Locais
  próximos.
* O *tutorial áudio* passou a chamar-se **tutorial guiado**.
* As definições foram arrumadas e *Repor as definições para os valores predefinidos* limpa agora tudo corretamente.

### Estabilidade

A versão 2.0 inclui uma longa lista de correções de falhas e bloqueios, entre eles o bloqueio da
aplicação no ecrã inicial, bloqueios ao repor as definições, falhas com um mapa transferido
danificado, falhas ao abrir os detalhes de um percurso a partir do ecrã principal, falhas ao mudar
de idioma e vários problemas comunicados automaticamente através da Play Store. O comportamento de
arranque e face à bateria também foi tornado mais robusto em telemóveis que fecham agressivamente as
aplicações em segundo plano.

### Elementos removidos
{: #things-that-have-been-removed }

* **O controlo por voz** foi removido. Nunca funcionou de forma suficientemente fiável para valer a
  pena mantê-lo, e os botões multimédia dos auscultadores cobrem em grande medida o mesmo — consulte
  [Ajuda sobre a utilização dos controlos multimédia]({{ "/users/help-using-media-controls.html" | relative_url }}).
  O Soundscape também está preparado para comandos de voz com o Gemini no Android 16 e posterior,
  mas só vão funcionar quando a Google disponibilizar esse suporte no Gemini.

## Comunicar-nos problemas

Se algo não estiver bem, gostaríamos de saber. Escreva para o Help Desk em
<{{ site.support_email }}>, ou pergunte no Slack se for membro da STA.

Se um anúncio esteve errado ou não aconteceu, uma gravação da sua viagem ajuda-nos imenso: podemos
reproduzi-la e ver exatamente com que dados o Soundscape estava a trabalhar. As instruções estão em
[Fornecer um registo de localização para depuração]({{ "/testing/test-instructions.html" | relative_url }}#providing-a-debug-location-trace).

## Uma nota sobre o iPhone

Tudo o que precede diz respeito à aplicação Android, mas vale a pena saber para onde foi o restante
trabalho desta versão. O Soundscape funciona agora também no iPhone e ambas as aplicações são
construídas a partir do mesmo código partilhado: os mesmos ecrãs, as mesmas formulações e os mesmos
anúncios. Assim, uma novidade como os anúncios de viagem descritos acima chega às duas ao mesmo
tempo, em vez de ser escrita duas vezes. É esta base comum que explica a demora da versão 2.0 e é
ela que deverá fazer com que as próximas versões cheguem mais depressa a ambas as plataformas. A
aplicação para iPhone está agora em beta pública através da aplicação TestFlight da Apple, e
qualquer pessoa pode aderir: instale o TestFlight a partir da App Store e abra
<https://testflight.apple.com/join/XFb7C5JN> no seu iPhone.

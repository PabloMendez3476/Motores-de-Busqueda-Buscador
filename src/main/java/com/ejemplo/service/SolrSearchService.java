package com.ejemplo.service;

import org.apache.solr.client.solrj.SolrQuery;
import org.apache.solr.client.solrj.SolrServerException;
import org.apache.solr.client.solrj.impl.HttpSolrClient;
import org.apache.solr.client.solrj.response.QueryResponse;
import org.apache.solr.common.SolrDocument;
import org.apache.solr.common.SolrDocumentList;
import org.springframework.stereotype.Service;

import com.ejemplo.dto.DocumentoDTO;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class SolrSearchService {

    private final HttpSolrClient solrClient;

    public SolrSearchService(HttpSolrClient solrClient) {
        this.solrClient = solrClient;
    }

    public List<DocumentoDTO> search(String queryString) throws SolrServerException, IOException {

        SolrQuery query = new SolrQuery();
        query.setQuery(queryString);

        QueryResponse response = solrClient.query(query);
        SolrDocumentList documents = response.getResults();

        List<DocumentoDTO> resultado = new ArrayList<>();

        for (SolrDocument doc : documents) {

            String id = (String) doc.getFieldValue("id");
            String texto = (String) doc.getFieldValue("Texto"); 

            DocumentoDTO dto = new DocumentoDTO(id, texto);
            resultado.add(dto);
        }

        return resultado;
    }
}
